package lk.nationalbanking.nbs.web.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.security.RoleConstants;

import java.io.IOException;

@WebServlet("/redirector")
public class RoleRedirectorServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        if (request.isUserInRole(RoleConstants.ADMIN)) {
            response.sendRedirect(request.getContextPath() + "/admin/admin_dashboard.jsp");
        } else if (request.isUserInRole(RoleConstants.STAFF)) {
            response.sendRedirect(request.getContextPath() + "/staff_dashboard.jsp");
        } else if (request.isUserInRole(RoleConstants.CUSTOMER)) {
            response.sendRedirect(request.getContextPath() + "/user/dashboard.jsp");
        } else {
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        }
    }
}
