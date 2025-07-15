package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.model.User;

import java.io.IOException;

@WebServlet("/user/edit-profile")
public class EditProfileServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getUserPrincipal().getName();
        User user = accountService.getUserByUsername(username); // ✅ UPDATED PART
        request.setAttribute("user", user);
        request.getRequestDispatcher("/user/edit_profile.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String mobileNumber = request.getParameter("mobileNumber");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "❌ Passwords do not match.");
        } else {
            try {
                accountService.updateUserProfile(username, mobileNumber, password); // ✅ UPDATED PART
                request.setAttribute("message", "✅ Profile updated successfully.");
            } catch (Exception e) {
                request.setAttribute("error", "❌ Failed to update profile: " + e.getMessage());
            }
        }

        User user = accountService.getUserByUsername(username);
        request.setAttribute("user", user);
        request.getRequestDispatcher("/user/edit_profile.jsp").forward(request, response);
    }
}
