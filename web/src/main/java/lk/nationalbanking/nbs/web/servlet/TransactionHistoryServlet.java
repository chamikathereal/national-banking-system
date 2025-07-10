package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.interfaces.TransactionService;
import lk.nationalbanking.nbs.core.model.Transaction;

import java.io.IOException;
import java.util.List;

@WebServlet("/user/transaction-history")
public class TransactionHistoryServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @EJB
    private TransactionService transactionService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accountNumber = request.getParameter("accountNumber");
        List<Transaction> transactions = transactionService.getTransactionsForAccount(accountNumber);
        request.setAttribute("transactions", transactions);
        request.setAttribute("accountNumber", accountNumber);
        request.getRequestDispatcher("/user/transaction_history.jsp").forward(request, response);
    }
}

