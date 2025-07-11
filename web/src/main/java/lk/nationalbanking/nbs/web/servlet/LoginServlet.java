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
import lk.nationalbanking.nbs.core.interfaces.AuditLogService;


import java.io.IOException;
import java.time.LocalDateTime;

// Adjust the URL pattern as needed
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

        System.out.println("Username: " + username);
        System.out.println("Password: " + password);

        System.out.println("Parameters: " + params.getCredential());
        System.out.println("Authentication status: " + status);


        if (status == AuthenticationStatus.SUCCESS) {
            auditLogService.log(username, "LOGIN", "SUCCESS", "User logged in successfully",LocalDateTime.now());

            System.out.println("User logged in successfully");
            response.sendRedirect(request.getContextPath() + "/redirector");
            //return;

        } else {
            System.out.println("User logged in failed");
            auditLogService.log(username, "LOGIN", "FAILURE", "Invalid credentials", LocalDateTime.now());
            response.sendRedirect(request.getContextPath() + "/login.jsp");
        }

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Forward GET requests to login.jsp
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }
}
