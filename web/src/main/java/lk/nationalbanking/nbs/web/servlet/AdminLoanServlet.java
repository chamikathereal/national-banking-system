package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import lk.nationalbanking.nbs.core.interfaces.LoanService;
import lk.nationalbanking.nbs.core.model.Loan;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/loan-requests")
@ServletSecurity(@HttpConstraint(rolesAllowed = {"ADMIN"}))
public class AdminLoanServlet extends HttpServlet {

    @EJB
    private LoanService loanService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Loan> loans = loanService.getAllLoans();
        req.setAttribute("loans", loans);
        req.getRequestDispatcher("/admin/admin_loans.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        String loanIdStr = req.getParameter("loanId");
        String message;
        try {
            Long loanId = Long.parseLong(loanIdStr);
            boolean approve = "approve".equalsIgnoreCase(action);
            message = loanService.processLoan(loanId, approve);
        } catch (Exception e) {
            message = "Error: " + e.getMessage();
        }
        req.setAttribute("message", message);

        // Reload loan list and forward
        List<Loan> loans = loanService.getAllLoans();
        req.setAttribute("loans", loans);
        req.getRequestDispatcher("/admin/admin_loans.jsp").forward(req, resp);
    }
}

