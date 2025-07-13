package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;
import lk.nationalbanking.nbs.core.model.Transaction;
import lk.nationalbanking.nbs.core.model.TransferDetails;

import java.math.BigDecimal;
import java.util.List;

@Remote
public interface TransactionService {
    void transferFunds(String fromAccountNumber, String toAccountNumber, BigDecimal amount, String description) throws Exception;
    void transferFundsSystem(TransferDetails transferDetails) throws Exception;
    void creditInterest(String accountNumber, BigDecimal amount, String description);
    List<Transaction> getTransactionsForAccount(String accountNumber);
}
