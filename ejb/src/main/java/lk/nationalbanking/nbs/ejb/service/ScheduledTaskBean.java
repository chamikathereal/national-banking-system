package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.Resource;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.Timeout;
import jakarta.ejb.Timer;
import jakarta.ejb.TimerConfig;
import jakarta.ejb.TimerService;
import lk.nationalbanking.nbs.core.exception.InsufficientFundsException;
import lk.nationalbanking.nbs.core.exception.InvalidAccountException;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.interfaces.ScheduledTask;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.TransferDetails;
import lk.nationalbanking.nbs.core.interfaces.TransactionService;
import lk.nationalbanking.nbs.core.util.RoleConstants;

import java.math.BigDecimal;
import java.util.Date;

@Stateless
public class ScheduledTaskBean implements ScheduledTask {

    @Resource
    private TimerService timerService;

    @EJB
    private TransactionService transactionService;

    @EJB
    private AccountService accountService;

    // Create a one time timer for each scheduled transfer
    @Override
    @RolesAllowed(RoleConstants.CUSTOMER)
    public void scheduleTransfer(String fromAccount, String toAccount, BigDecimal amount,
                                 String description, Date execTime, String schedulerUsername ,String transactionType)
            throws InsufficientFundsException, InvalidAccountException {

        if (accountService.getAccountByNumber(toAccount) == null ) {
            throw new InvalidAccountException("Invalid account number. Please check the account numbers.");
        }
        if (!hasEnoughBalance(fromAccount, amount)) {
            System.out.println("Not enough funds to schedule transfer");
            throw new InsufficientFundsException("Not enough funds to schedule transfer in your account: " + fromAccount);

        }
        TransferDetails transferDetails = new TransferDetails(fromAccount, toAccount, amount, description, schedulerUsername, transactionType);
        TimerConfig config = new TimerConfig(transferDetails, false);
        timerService.createSingleActionTimer(execTime, config);

    }

    // Method called when the timer fires
    @Override
    @Timeout
    public void executeScheduledTransfer(Timer timer) {
        TransferDetails transferDetails = (TransferDetails) timer.getInfo();
        try {
            transactionService.transferFundsSystem(transferDetails);
            System.out.println("Scheduled transfer executed: " + transferDetails);
        } catch (Exception e) {
            System.err.println("Scheduled transfer failed: " + transferDetails + " Error: " + e.getMessage());
        }
    }

    private boolean hasEnoughBalance(String accountNumber, BigDecimal amount) {
        Account account = accountService.getAccountByNumber(accountNumber);
        if (account == null) {
            return false;
        }

        BigDecimal balance = account.getBalance();
        return balance != null && balance.compareTo(amount) >= 0;
    }

}
