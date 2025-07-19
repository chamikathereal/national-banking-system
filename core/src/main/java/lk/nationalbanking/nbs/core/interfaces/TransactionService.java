package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;
import lk.nationalbanking.nbs.core.exception.InsufficientFundsException;
import lk.nationalbanking.nbs.core.exception.InvalidAccountException;
import lk.nationalbanking.nbs.core.model.Transaction;
import lk.nationalbanking.nbs.core.model.TransferDetails;

import java.math.BigDecimal;
import java.util.List;

@Remote
public interface TransactionService {
    void transferFunds(String fromAccountNumber, String toAccountNumber,
                       BigDecimal amount, String description, String transactionType) throws InsufficientFundsException, InvalidAccountException;
    void transferFundsSystem(TransferDetails transferDetails) throws InsufficientFundsException,InvalidAccountException;
    void creditInterest(TransferDetails transferDetails);
    List<Transaction> getTransactionsForAccount(String accountNumber);
}
