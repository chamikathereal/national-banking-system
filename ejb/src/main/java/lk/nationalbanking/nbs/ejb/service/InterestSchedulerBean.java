package lk.nationalbanking.nbs.ejb.service;

import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.ejb.Schedule;
import jakarta.ejb.EJB;
import lk.nationalbanking.nbs.ejb.service.InterestCalculatorBean;

@Singleton
@Startup
public class InterestSchedulerBean {

    @EJB
    private InterestCalculatorBean interestCalculatorBean;

    //Testing
    //@Schedule(second = "*/5", minute = "*", hour = "*", persistent = false)
    //@Schedule(second = "0", minute = "*", hour = "*", persistent = false)
    @Schedule(dayOfMonth = "1", hour = "0", minute = "0", second = "0", persistent = false)
    public void execute() {
        interestCalculatorBean.applyInterestToAllAccounts();
    }
}
