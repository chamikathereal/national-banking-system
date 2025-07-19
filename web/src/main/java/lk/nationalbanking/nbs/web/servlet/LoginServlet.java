package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.security.enterprise.AuthenticationStatus;
import jakarta.security.enterprise.SecurityContext;
import jakarta.security.enterprise.authentication.mechanism.http.AuthenticationParameters;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.enums.AuditAction;
import lk.nationalbanking.nbs.core.exception.LoginFailedException;
import lk.nationalbanking.nbs.core.interfaces.AuditLogService;


import java.io.IOException;
import java.time.LocalDateTime;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Inject
    private SecurityContext securityContext;

    @EJB
    private AuditLogService auditLogService;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        AuthenticationParameters params = AuthenticationParameters.withParams()
                .credential(new UsernamePasswordCredential(username, password));
        AuthenticationStatus status = securityContext.authenticate(request, response, params);

        try {
            if (status == AuthenticationStatus.SUCCESS) {
                auditLogService.log(username, AuditAction.LOGIN, "SUCCESS", "User logged in successfully", LocalDateTime.now());
                response.sendRedirect(request.getContextPath() + "/redirector");
            } else {
                auditLogService.log(username, AuditAction.LOGIN, "FAILURE", "Invalid credentials", LocalDateTime.now());
                throw new LoginFailedException("Invalid username or password");
            }
        } catch (LoginFailedException e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }

    }


    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/login.jsp").forward(request, response);
        System.out.println("doGet is called");
    }
}
