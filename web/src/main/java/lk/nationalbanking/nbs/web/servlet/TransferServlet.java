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
import lk.nationalbanking.nbs.core.interfaces.TransactionService;
import lk.nationalbanking.nbs.core.model.Account;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/user/transfer")
public class TransferServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @EJB
    private TransactionService transactionService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getUserPrincipal().getName();
        List<Account> accounts = accountService.getAccountsForUser(username);
        request.setAttribute("accounts", accounts);
        request.getRequestDispatcher("/user/transfer.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String fromAccount = request.getParameter("fromAccount");
        String toAccount = request.getParameter("toAccount");
        String amountStr = request.getParameter("amount");
        String description = request.getParameter("description");

        String transactionType = "MANUAL TRANSFER";

        if (amountStr == null || amountStr.trim().isEmpty()) {
            request.setAttribute("error", "Amount is required.");
            return;
        }
        BigDecimal amount = new BigDecimal(amountStr);


        try {
            transactionService.transferFunds(fromAccount, toAccount, amount, description,transactionType);
            request.setAttribute("message", "Transfer successful!");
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
        request.getRequestDispatcher("/user/transfer.jsp").forward(request, response);
    }
}

