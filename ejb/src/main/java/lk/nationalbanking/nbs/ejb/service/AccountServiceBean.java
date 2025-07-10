package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.model.Account;

import java.util.List;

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

    @Override
    @RolesAllowed("ADMIN")
    public void createAccount(Account account) {
        em.persist(account);
    }

    // Add update/deactivate/approve methods as needed
}
