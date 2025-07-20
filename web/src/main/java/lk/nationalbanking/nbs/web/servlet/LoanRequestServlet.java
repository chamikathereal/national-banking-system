package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.interfaces.LoanService;
import lk.nationalbanking.nbs.core.model.Account;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/user/request-loan")
public class LoanRequestServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @EJB
    private LoanService loanServiceBean;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getUserPrincipal().getName();
        List<Account> accounts = accountService.getAccountsForUser(username);
        req.setAttribute("accounts", accounts);
        req.getRequestDispatcher("/user/loan_request.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String accountNumber = req.getParameter("accountNumber");
        String amountStr = req.getParameter("amount");
        try {
            BigDecimal amount = new BigDecimal(amountStr);
            loanServiceBean.requestLoan(accountNumber, amount);
            req.setAttribute("message", "Loan request submitted!");
        } catch (Exception e) {
            req.setAttribute("error", "Failed to request loan: " + e.getMessage());
        }
        doGet(req, resp);
    }
}
