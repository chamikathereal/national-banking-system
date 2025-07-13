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

    @Schedule(second = "*/5", minute = "*", hour = "*", persistent = false)
    public void execute() {
        //interestCalculatorBean.applyInterestToAllAccounts();
    }
}
