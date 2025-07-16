package lk.nationalbanking.nbs.ejb.service;

import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Schedule;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import lk.nationalbanking.nbs.core.interfaces.AccountService;

@Singleton
@Startup
public class DailyBalanceCheckBean {

    @EJB
    private AccountService accountService;

    @PostConstruct
    public void init() {
        System.out.println("Inside DailyBalanceCheckBean...........");
    }

    //Testing
    //@Schedule(second = "*/5", minute = "*", hour = "*", persistent = true)

    @Schedule(hour = "23", minute = "59", second = "59", persistent = true)
    public void dailyBalanceCheck() {
        System.out.println("Running daily balance check...");
        accountService.updateDailyAccountBalances();
    }

}
