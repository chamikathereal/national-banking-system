package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.User;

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
    public Account getAccountByNumber(String accountNumber) {
        return em.createQuery("SELECT a FROM Account a WHERE a.accountNumber = :accNum", Account.class)
                .setParameter("accNum", accountNumber)
                .getSingleResult();
    }

    // ✅ NEW METHOD ADDED to handle user registration in EJB
    @Override
    @RolesAllowed("ADMIN")
    public void registerNewUser(String username, String password, String role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);

        // ✅ NEW: Set the role
        Set<String> roles = new HashSet<>();
        roles.add(role); // e.g., "CUSTOMER"
        user.setRoles(roles);

        em.persist(user);
    }

    @Override
    @RolesAllowed("ADMIN")
    public void createAccount(Account account) {
        em.persist(account);
    }



    // Add update/deactivate/approve methods as needed
}
