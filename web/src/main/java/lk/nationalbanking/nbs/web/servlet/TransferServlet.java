package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.ejb.service.AccountServiceBean;
import lk.nationalbanking.nbs.ejb.service.TransactionServiceBean;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/transfer")
public class TransferServlet extends HttpServlet {

    @Inject
    private AccountServiceBean accountService;

    @Inject
    private TransactionServiceBean transactionService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Show the user's accounts for the "from" dropdown
        String username = request.getUserPrincipal().getName();
        List<Account> accounts = accountService.getAccountsForUser(username);
        request.setAttribute("accounts", accounts);
        request.getRequestDispatcher("/transfer.jsp").forward(request, response);
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String fromAccount = request.getParameter("fromAccount");
        String toAccount = request.getParameter("toAccount");
        String amountStr = request.getParameter("amount");
        String description = request.getParameter("description");

        try {
            BigDecimal amount = new BigDecimal(amountStr);
            transactionService.transferFunds(fromAccount, toAccount, amount, description);
            request.setAttribute("message", "Transfer successful!");
        } catch (Exception e) {
            request.setAttribute("error", e.getMessage());
        }

        // Reload accounts for the form
        String username = request.getUserPrincipal().getName();
        List<Account> accounts = accountService.getAccountsForUser(username);
        request.setAttribute("accounts", accounts);
        request.getRequestDispatcher("/transfer.jsp").forward(request, response);
    }
}

