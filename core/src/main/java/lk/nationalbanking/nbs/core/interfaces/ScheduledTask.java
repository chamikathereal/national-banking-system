package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;
import jakarta.ejb.Timer;

import java.math.BigDecimal;
import java.util.Date;

@Remote
public interface ScheduledTask {
    void scheduleTransfer(String fromAccount, String toAccount, BigDecimal amount, String description, Date execTime, String schedulerUsername);
    void executeScheduledTransfer(Timer timer);
}
