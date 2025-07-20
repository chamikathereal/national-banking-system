package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;
import lk.nationalbanking.nbs.core.interfaces.LoanService;
import lk.nationalbanking.nbs.core.model.Loan;

@WebServlet("/user/loan-history")
public class CustomerLoanHistoryServlet extends HttpServlet {

    @EJB
    private LoanService loanService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String username = req.getUserPrincipal().getName();
        List<Loan> loans = loanService.getLoansForUser(username);
        req.setAttribute("loans", loans);
        req.getRequestDispatcher("/user/user_loans.jsp").forward(req, resp);
    }
}
