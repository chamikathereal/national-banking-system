package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.nationalbanking.nbs.core.exception.InsufficientFundsException;
import lk.nationalbanking.nbs.core.exception.InvalidAccountException;
import lk.nationalbanking.nbs.core.interfaces.TransactionService;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.Transaction;
import lk.nationalbanking.nbs.core.model.TransferDetails;
import lk.nationalbanking.nbs.core.util.AuditContext;
import lk.nationalbanking.nbs.core.util.RoleConstants;
import lk.nationalbanking.nbs.ejb.annotation.Audit;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
public class TransactionServiceBean implements TransactionService {

    @PersistenceContext
    private EntityManager em;

    @Override
    @RolesAllowed(RoleConstants.CUSTOMER)
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    @Audit
    public void transferFunds(String fromAccountNumber, String toAccountNumber, BigDecimal amount, String description,String transactionType)
            throws InsufficientFundsException,InvalidAccountException {
        performTransfer(fromAccountNumber, toAccountNumber, amount, description , transactionType);
    }


    @Override
    @PermitAll
    @TransactionAttribute(TransactionAttributeType.REQUIRED)
    @Audit
    public void transferFundsSystem(TransferDetails transferDetails) throws InsufficientFundsException, InvalidAccountException {
        performTransfer(
                transferDetails.getFromAccount(),
                transferDetails.getToAccount(),
                transferDetails.getAmount(),
                transferDetails.getDescription(),
                transferDetails.getTransactionType()
        );

        String detail = String.format("LKR %.2f successfully transferred to %s from %s",
                transferDetails.getAmount(),
                transferDetails.getToAccount(),
                transferDetails.getFromAccount());
        AuditContext.setDetails(detail);
    }

    @Override
    @PermitAll
    @Audit
    public void creditInterest(TransferDetails transferDetails) {
        System.out.println("Scheduled task triggered! Executing interest calculation...");
        Account account = em.createQuery("SELECT a FROM Account a WHERE a.accountNumber = :accNum", Account.class)
                .setParameter("accNum", transferDetails.getToAccount())
                .getSingleResult();

        BigDecimal amount = transferDetails.getAmount();

        account.setBalance(account.getBalance().add(amount));
        em.persist(new Transaction("INTEREST", account, amount, LocalDateTime.now(), "SUCCESS", transferDetails.getDescription()));
        em.merge(account);

        String detail = String.format("LKR %.2f interest credited to account %s", amount, transferDetails.getToAccount());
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

    private void performTransfer(String fromAccountNumber, String toAccountNumber, BigDecimal amount, String description,String transactionType) throws InsufficientFundsException,InvalidAccountException {
        List<Account> accounts = em.createQuery(
                        "SELECT a FROM Account a WHERE a.accountNumber IN (:a1, :a2) ORDER BY a.accountNumber",
                        Account.class)
                .setParameter("a1", fromAccountNumber)
                .setParameter("a2", toAccountNumber)
                .getResultList();

        if (accounts.size() < 2) {
            throw new InvalidAccountException("Invalid account number. Please check the account numbers.");
        }

        Account from = accounts.get(0).getAccountNumber().equals(fromAccountNumber) ? accounts.get(0) : accounts.get(1);
        Account to = accounts.get(0).getAccountNumber().equals(fromAccountNumber) ? accounts.get(1) : accounts.get(0);

        if (from.getBalance().compareTo(amount) < 0) {
            throw new InsufficientFundsException("Insufficient funds in your account " + fromAccountNumber);
        }

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        em.persist(new Transaction(transactionType, from, amount.negate(), LocalDateTime.now(), "SUCCESS", description));
        em.persist(new Transaction(transactionType, to, amount, LocalDateTime.now(), "SUCCESS", description));

        em.merge(from);
        em.merge(to);

        String detail = String.format("LKR %.2f successfully transferred to %s from %s", amount, toAccountNumber, fromAccountNumber);
        AuditContext.setDetails(detail);
    }

}
