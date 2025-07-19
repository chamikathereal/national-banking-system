package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.ejb.EJBAccessException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.exception.InsufficientFundsException;
import lk.nationalbanking.nbs.core.exception.InvalidAccountException;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.interfaces.ScheduledTask;
import lk.nationalbanking.nbs.core.model.Account;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/user/schedule-transfer")
public class ScheduleTransferServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @EJB
    private ScheduledTask scheduledTask;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getUserPrincipal().getName();
        List<Account> accounts = accountService.getAccountsForUser(username);
        request.setAttribute("accounts", accounts);
        request.getRequestDispatcher("/user/schedule_transfer.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String fromAccount = request.getParameter("fromAccount");
            String toAccount = request.getParameter("toAccount");
            String amountStr = request.getParameter("amount");
            String description = request.getParameter("description");
            String execTimeStr = request.getParameter("execTime");

            BigDecimal amount = new BigDecimal(amountStr);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm");
            Date execTime = sdf.parse(execTimeStr);

            String transactionType = "SCHEDULED TRANSFER";

            String schedulerUsername = request.getUserPrincipal().getName();
            scheduledTask.scheduleTransfer(fromAccount, toAccount, amount, description, execTime, schedulerUsername,transactionType);

            request.setAttribute("message", "Scheduled transfer created successfully!");

        } catch (InsufficientFundsException | InvalidAccountException e) {
            request.setAttribute("error", e.getMessage());
        } catch (EJBAccessException e) {
            request.setAttribute("error", "You are not authorized to perform this operation.");
            request.getRequestDispatcher("/error/unauthorized.jsp").forward(request, response);
            return;
        } catch (Exception e) {
            request.setAttribute("error", "An unexpected error occurred. Please try again.");
            e.printStackTrace();
        }

        String username = request.getUserPrincipal().getName();
        List<Account> accounts = accountService.getAccountsForUser(username);
        request.setAttribute("accounts", accounts);
        request.getRequestDispatcher("/user/schedule_transfer.jsp").forward(request, response);
    }

}
