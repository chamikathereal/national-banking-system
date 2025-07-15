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
    //@Schedule(second = "*/5", minute = "*", hour = "*", persistent = true)
    @Schedule(second = "0", minute = "*/2", hour = "*", persistent = true)
    //@Schedule(dayOfMonth = "1", hour = "0", minute = "0", second = "0", persistent = true)
    public void execute() {
        interestCalculatorBean.applyInterestToAllAccounts();
    }
}
