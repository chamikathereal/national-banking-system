package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.interfaces.TransactionService;
import lk.nationalbanking.nbs.core.model.Transaction;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/transaction-history")
@ServletSecurity(@HttpConstraint(rolesAllowed = {"ADMIN"}))
public class AdminTransactionHistoryServlet extends HttpServlet {

    @EJB
    private TransactionService transactionService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accountNumber = request.getParameter("accountNumber");
        List<Transaction> transactions = transactionService.getTransactionsForAccount(accountNumber);
        request.setAttribute("transactions", transactions);
        request.setAttribute("accountNumber", accountNumber);
        request.getRequestDispatcher("/admin/transaction_history.jsp").forward(request, response);
    }
}

