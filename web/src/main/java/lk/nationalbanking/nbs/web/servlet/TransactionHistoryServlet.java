package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.model.Transaction;
import lk.nationalbanking.nbs.ejb.service.AccountServiceBean;
import lk.nationalbanking.nbs.ejb.service.TransactionServiceBean;

import java.io.IOException;
import java.util.List;

@WebServlet("/user/transactionHistory")
public class TransactionHistoryServlet extends HttpServlet {

    @Inject
    private AccountServiceBean accountService;

    @Inject
    private TransactionServiceBean transactionService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accountNumber = request.getParameter("accountNumber");
        List<Transaction> transactions = transactionService.getTransactionsForAccount(accountNumber);
        request.setAttribute("transactions", transactions);
        request.setAttribute("accountNumber", accountNumber);
        request.getRequestDispatcher("/user/transaction_history.jsp").forward(request, response);
    }
}

