package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;
import jakarta.ejb.Timer;
import lk.nationalbanking.nbs.core.exception.InsufficientFundsException;
import lk.nationalbanking.nbs.core.exception.InvalidAccountException;

import java.math.BigDecimal;
import java.util.Date;

@Remote
public interface ScheduledTask {
    void scheduleTransfer(String fromAccount, String toAccount, BigDecimal amount, String description, Date execTime, String schedulerUsername, String transactionType)
            throws InsufficientFundsException, InvalidAccountException;
    void executeScheduledTransfer(Timer timer);
}
