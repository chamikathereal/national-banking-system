package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import lk.nationalbanking.nbs.core.enums.AccountType;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.mail.LoginDetailsMail;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.User;
import lk.nationalbanking.nbs.core.provider.MailServiceProvider;
import lk.nationalbanking.nbs.core.util.AuditContext;
import lk.nationalbanking.nbs.ejb.annotation.Audit;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Stateless
public class AccountServiceBean implements AccountService {

    @PersistenceContext
    private EntityManager em;

    @Override
    @RolesAllowed({"CUSTOMER", "ADMIN"})
    public List<Account> getAccountsForUser(String username) {
        return em.createQuery("SELECT a FROM Account a WHERE a.user.username = :username", Account.class)
                .setParameter("username", username)
                .getResultList();
    }

    @Override
    @RolesAllowed({"CUSTOMER", "ADMIN"})
    public User getUserByUsername(String username) {
        return em.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
                .setParameter("username", username)
                .getSingleResult();
    }

    @Override
    @RolesAllowed({"CUSTOMER", "ADMIN"})
    public Account getAccountByNumber(String accountNumber) {
        try {
            return em.createQuery("SELECT a FROM Account a WHERE a.accountNumber = :accNum", Account.class)
                    .setParameter("accNum", accountNumber)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    @Override
    @RolesAllowed("ADMIN")
    public String getNextAccountNumber() {
        try {
            String maxAccountNumber = em.createQuery(
                    "SELECT MAX(a.accountNumber) FROM Account a", String.class
            ).getSingleResult();

            long next = (maxAccountNumber != null) ? Long.parseLong(maxAccountNumber) + 1 : 1L;
            return String.format("%012d", next);
        } catch (Exception e) {
            return "000000000001"; // fallback
        }
    }

    @Override
    @RolesAllowed("ADMIN")
    @Audit
    public User getOrCreateUser(String username, String defaultPassword, String role, String firstName, String lastName, String mobileNumber,String accountNumber) {
        try {
            return em.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
                    .setParameter("username", username)
                    .getSingleResult();
        } catch (NoResultException e) {
            User user = new User();
            user.setUsername(username);
            user.setPassword(defaultPassword);
            user.setFirstName(firstName); // ✅ NEW
            user.setLastName(lastName);   // ✅ NEW
            user.setMobileNumber(mobileNumber);

            Set<String> roles = new HashSet<>();
            roles.add(role);
            user.setRoles(roles);

            Account account = new Account();
            String accountNu = account.getAccountNumber();
            System.out.println("accountNu = " + accountNu);

            LoginDetailsMail mail = new LoginDetailsMail(username, firstName,lastName,accountNumber,defaultPassword);
            MailServiceProvider.getInstance().sendMail(mail);

            em.persist(user);

            // ✅ UPDATED: Add audit details
            String fullName = firstName + " " + lastName;
            String detail = String.format("%s (%s) has been registered.", fullName, username);
            AuditContext.setDetails(detail);

            return user;
        }
    }

    @Override
    @RolesAllowed("ADMIN")
    @Audit // ✅ UPDATED: Enable auditing for this method
    public void createAccount(Account account) {
        em.persist(account);

        // ✅ UPDATED: Add audit details
        User user = account.getUser();
        String name = user.getFirstName() + " " + user.getLastName();
        StringBuilder details = new StringBuilder();
        details.append(name)
                .append(" (").append(user.getUsername()).append(") ")
                .append("has created an ")
                .append(account.getAccountType()).append(" account with account number ")
                .append(account.getAccountNumber())
                .append(". Initial Balance: LKR ")
                .append(account.getBalance());

        if (account.getAccountType() == AccountType.SAVINGS) {
            details.append(", Interest Rate: ").append(account.getInterestRate());
        }

        AuditContext.setDetails(details.toString());
    }

    @Override
    @RolesAllowed({"CUSTOMER", "ADMIN"})
    @Audit
    public void updateUserProfile(String username, String mobileNumber, String password) {
        User user = getUserByUsername(username);
        user.setMobileNumber(mobileNumber);
        user.setPassword(password);
        em.merge(user);

        // ✅ Add audit log details
        String details = String.format("User (%s) updated their profile: mobile or password.", username);
        AuditContext.setDetails(details);
    }

    @Override
    @RolesAllowed("ADMIN")
    public List<User> getAllUsersWithAccounts() {
        return em.createQuery(
                "SELECT DISTINCT u FROM User u LEFT JOIN FETCH u.accounts LEFT JOIN FETCH u.roles", User.class
        ).getResultList();
    }

    @Override
    @RolesAllowed("ADMIN")
    @Audit
    public void adminUpdateUserAccount(String accountNumber, String username, String firstName, String lastName,
                                       String mobileNumber, String status, String accountType, BigDecimal interestRate) {

        User user = em.find(User.class, username);
        Account account = getAccountByNumber(accountNumber);

        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setMobileNumber(mobileNumber);

        account.setStatus(status);
        account.setAccountType(AccountType.valueOf(accountType));
        account.setInterestRate(interestRate);

        em.merge(user);
        em.merge(account);

        String details = String.format("Admin updated account %s for user %s (%s %s).",
                accountNumber, username, firstName, lastName);
        AuditContext.setDetails(details);
    }


}
