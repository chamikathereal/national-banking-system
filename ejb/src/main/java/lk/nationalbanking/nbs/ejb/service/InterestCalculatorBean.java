package lk.nationalbanking.nbs.ejb.service;

import jakarta.ejb.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.nationalbanking.nbs.core.interfaces.TransactionService;
import lk.nationalbanking.nbs.core.model.Account;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.List;

@Stateless
public class InterestCalculatorBean {

    @PersistenceContext
    private EntityManager em;

    @EJB
    private TransactionService transactionService;

    public void applyInterestToAllAccounts() {
        //System.out.println("Applying interest to all accounts");
        List<Account> accounts = em.createQuery(
                        "SELECT a FROM Account a WHERE a.accountType = :type", Account.class)
                .setParameter("type", "SAVINGS")
                .getResultList();

        for (Account account : accounts) {
            BigDecimal interest = calculateInterest(account);
            if (interest.compareTo(BigDecimal.ZERO) > 0) {
                transactionService.creditInterest(account.getAccountNumber(), interest, "Monthly interest credit");
            }
        }
    }

    private BigDecimal calculateInterest(Account account) {
        // Example: monthly interest
        BigDecimal rate = account.getInterestRate();
        BigDecimal monthlyRate = rate.divide(BigDecimal.valueOf(12), MathContext.DECIMAL128);
        return account.getBalance().multiply(monthlyRate).setScale(2, RoundingMode.HALF_UP);
    }
}

