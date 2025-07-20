package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.Resource;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.*;
import jakarta.inject.Inject;
import jakarta.persistence.*;
import jakarta.transaction.UserTransaction;
import lk.nationalbanking.nbs.core.interfaces.LoanService;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.Loan;
import lk.nationalbanking.nbs.core.model.User;
import lk.nationalbanking.nbs.core.util.RoleConstants;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class LoanServiceBean implements LoanService {

    @PersistenceContext
    private EntityManager em;

    @Inject
    private UserTransaction userTransaction;

    // User requests a loan
    @Override
    public void requestLoan(String accountNumber, BigDecimal amount) {
        try {
            userTransaction.begin();

            Account account = em.createQuery("SELECT a FROM Account a WHERE a.accountNumber = :accNum", Account.class)
                    .setParameter("accNum", accountNumber)
                    .getSingleResult();

            Loan loan = new Loan();
            loan.setAccount(account);
            loan.setAmount(amount);
            loan.setRequestDateTime(LocalDateTime.now());
            loan.setStatus("PENDING");
            em.persist(loan);

            userTransaction.commit();
        } catch (Exception e) {
            try {
                userTransaction.rollback();
            } catch (Exception ignored) {}
            // Optionally propagate/handle exception
            throw new EJBException("Loan request failed", e);
        }
    }


    // Admin lists all loans (optionally filter by status)
    @Override
    public List<Loan> getAllLoans() {
        return em.createQuery(
                "SELECT l FROM Loan l JOIN FETCH l.account a JOIN FETCH a.user", Loan.class
        ).getResultList();
    }

    @Override
    public List<Loan> getLoansForUser(String username) {
        return em.createQuery(
                        "SELECT l FROM Loan l WHERE l.account.user.username = :username ORDER BY l.requestDateTime DESC", Loan.class)
                .setParameter("username", username)
                .getResultList();
    }

    // Approve or reject a loan (atomic with UserTransaction)
    @Override
    @RolesAllowed(RoleConstants.ADMIN)
    public String processLoan(Long loanId, boolean approve) {
        try {
            userTransaction.begin();
            Loan loan = em.find(Loan.class, loanId);
            if (loan == null || !"PENDING".equals(loan.getStatus())) {
                userTransaction.rollback();
                return "Loan request not found or already processed.";
            }
            if (approve) {
                // Debit from National Bank's main account
                Account bankAccount = em.createQuery("SELECT a FROM Account a WHERE a.accountNumber = :accNum", Account.class)
                        .setParameter("accNum", "NATIONAL_BANK_ACCOUNT")
                        .getSingleResult();

                if (bankAccount.getBalance().compareTo(loan.getAmount()) < 0) {
                    userTransaction.rollback();
                    return "Insufficient bank funds!";
                }
                bankAccount.setBalance(bankAccount.getBalance().subtract(loan.getAmount()));
                em.merge(bankAccount);

                // Credit to user account
                Account userAccount = loan.getAccount();
                userAccount.setBalance(userAccount.getBalance().add(loan.getAmount()));
                em.merge(userAccount);

                // Mark loan approved
                loan.setStatus("APPROVED");
                em.merge(loan);
            } else {
                loan.setStatus("REJECTED");
                em.merge(loan);
            }
            userTransaction.commit();
            return "Loan " + (approve ? "approved" : "rejected") + " successfully.";
        } catch (Exception e) {
            try { userTransaction.rollback(); } catch (Exception ignored) {}
            return "Error processing loan: " + e.getMessage();
        }
    }
}
