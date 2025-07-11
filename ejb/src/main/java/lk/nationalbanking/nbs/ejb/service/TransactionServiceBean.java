package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.nationalbanking.nbs.core.interfaces.TransactionService;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.Transaction;
import lk.nationalbanking.nbs.core.util.AuditContext;
import lk.nationalbanking.nbs.core.util.RoleConstants;
import lk.nationalbanking.nbs.ejb.annotation.Audit;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
@Audit
public class TransactionServiceBean implements TransactionService {

    @PersistenceContext
    private EntityManager em;

    @Override
    @RolesAllowed(RoleConstants.CUSTOMER)
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    public void transferFunds(String fromAccountNumber, String toAccountNumber, BigDecimal amount, String description) throws Exception {
        Account from = em.createQuery("SELECT a FROM Account a WHERE a.accountNumber = :accNum", Account.class)
                .setParameter("accNum", fromAccountNumber)
                .getSingleResult();
        Account to = em.createQuery("SELECT a FROM Account a WHERE a.accountNumber = :accNum", Account.class)
                .setParameter("accNum", toAccountNumber)
                .getSingleResult();

        if (from.getBalance().compareTo(amount) < 0) {
            throw new Exception("Insufficient funds");
        }

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        em.persist(new Transaction("TRANSFER", from, amount.negate(), LocalDateTime.now(), "SUCCESS", description));
        em.persist(new Transaction("TRANSFER", to, amount, LocalDateTime.now(), "SUCCESS", description));

        em.merge(from);
        em.merge(to);

        // Set dynamic audit details
        String detail = String.format("LKR %.2f successfully transferred to %s from %s",
                amount, toAccountNumber, fromAccountNumber);
        AuditContext.setDetails(detail);
    }

    @Override
    public List<Transaction> getTransactionsForAccount(String accountNumber) {
        return em.createQuery(
                        "SELECT t FROM Transaction t WHERE t.account.accountNumber = :accountNumber ORDER BY t.timestamp DESC",
                        Transaction.class)
                .setParameter("accountNumber", accountNumber)
                .getResultList();
    }
}
