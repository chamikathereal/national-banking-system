package lk.nationalbanking.nbs.ejb.service;

import jakarta.ejb.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.nationalbanking.nbs.core.enums.AccountType;
import lk.nationalbanking.nbs.core.interfaces.TransactionService;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.TransferDetails;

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
                .setParameter("type", AccountType.SAVINGS)
                .getResultList();

        System.out.println("✅ Accounts matched: " + accounts.size());

        for (Account account : accounts) {
            BigDecimal interest = calculateInterest(account);
            if (interest.compareTo(BigDecimal.ZERO) > 0) {
                TransferDetails details = new TransferDetails();
                details.setFromAccount("SYSTEM"); // optional
                details.setToAccount(account.getAccountNumber());
                details.setAmount(interest);
                details.setDescription("Monthly interest credit");
                details.setSchedulerUsername(account.getUser().getUsername()); // important for audit
                transactionService.creditInterest(details);

                System.out.println("From account " + account.getAccountNumber() + " to account " + account.getAccountNumber() + " with interest " + interest +
                "date" + details.getDescription());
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

