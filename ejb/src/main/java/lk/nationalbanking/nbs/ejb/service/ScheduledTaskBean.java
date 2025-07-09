package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.Resource;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.Timeout;
import jakarta.ejb.Timer;
import jakarta.ejb.TimerConfig;
import jakarta.ejb.TimerService;
import jakarta.inject.Inject;
import lk.nationalbanking.nbs.core.model.TransferDetails;

import java.math.BigDecimal;

@Stateless
public class ScheduledTaskBean {

    @Resource
    TimerService timerService;

    @Inject
    private TransactionServiceBean transactionService;

    public void scheduleTransfer(String fromAcc, String toAcc, BigDecimal amount, String description, java.util.Date execTime) {
        TransferDetails details = new TransferDetails(fromAcc, toAcc, amount, description);
        TimerConfig config = new TimerConfig(details, false);
        timerService.createSingleActionTimer(execTime, config);
    }

    @Timeout
    public void executeScheduledTransfer(Timer timer) {
        TransferDetails details = (TransferDetails) timer.getInfo();
        try {
            transactionService.transferFunds(
                    details.getFromAccount(),
                    details.getToAccount(),
                    details.getAmount(),
                    details.getDescription()
            );
            System.out.println("Scheduled transfer executed: " + details);
            // Optionally, log to your audit log
        } catch (Exception e) {
            System.err.println("Scheduled transfer failed: " + details + " Error: " + e.getMessage());
            // Optionally, log to your audit log
        }
    }
}
