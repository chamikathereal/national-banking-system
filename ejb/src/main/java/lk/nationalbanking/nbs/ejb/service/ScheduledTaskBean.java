package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.Resource;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;
import jakarta.ejb.Timeout;
import jakarta.ejb.Timer;
import jakarta.ejb.TimerConfig;
import jakarta.ejb.TimerService;
import lk.nationalbanking.nbs.core.interfaces.ScheduledTask;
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

    @Override
    @RolesAllowed(RoleConstants.CUSTOMER)
    public void scheduleTransfer(String fromAccount, String toAccount, BigDecimal amount, String description, Date execTime, String schedulerUsername) {
        TransferDetails transferDetails = new TransferDetails(fromAccount, toAccount, amount, description, schedulerUsername);
        TimerConfig config = new TimerConfig(transferDetails, false);
        timerService.createSingleActionTimer(execTime, config);

    }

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



}
