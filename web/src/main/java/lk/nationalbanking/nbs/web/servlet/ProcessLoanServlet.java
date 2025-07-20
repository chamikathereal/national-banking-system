package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.http.*;
import jakarta.servlet.ServletException;
import lk.nationalbanking.nbs.core.interfaces.LoanService;

import java.io.IOException;

@WebServlet("/admin/process-loan")
@ServletSecurity(@HttpConstraint(rolesAllowed = {"ADMIN"}))
public class ProcessLoanServlet extends HttpServlet {

    @EJB
    private LoanService loanService;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.getWriter().write("ProcessLoanServlet reachable with GET");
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
        // Reload loan list
        req.getRequestDispatcher("/admin/loan-requests").forward(req, resp);
    }
}
