package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;
import lk.nationalbanking.nbs.core.model.Loan;

import java.math.BigDecimal;
import java.util.List;

@Remote
public interface LoanService {
    void requestLoan(String accountNumber, BigDecimal amount);
    String processLoan(Long loanId, boolean approve);
    List<Loan> getAllLoans();
    List<Loan> getLoansForUser(String username);
}
