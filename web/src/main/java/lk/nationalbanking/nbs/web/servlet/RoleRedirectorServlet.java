package lk.nationalbanking.nbs.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.enums.UserRole;


import java.io.IOException;

@WebServlet("/redirector")
public class RoleRedirectorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        UserRole role = UserRole.fromRequest(request);
        if (role != null) {
            response.sendRedirect(request.getContextPath() + role.getRedirectPath());
        } else {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        }
    }
}
