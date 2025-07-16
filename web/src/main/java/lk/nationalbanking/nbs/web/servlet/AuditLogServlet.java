package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.HttpConstraint;
import jakarta.servlet.annotation.ServletSecurity;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.model.AuditLog;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/audit-logs")
@ServletSecurity(@HttpConstraint(rolesAllowed = {"ADMIN"}))
public class AuditLogServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<AuditLog> auditLogs = accountService.getAllAuditLogs();
        request.setAttribute("auditLogs", auditLogs);
        request.getRequestDispatcher("/admin/audit_logs.jsp").forward(request, response);
    }
}
