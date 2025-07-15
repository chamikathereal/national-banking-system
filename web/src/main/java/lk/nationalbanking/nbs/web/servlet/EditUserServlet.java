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
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.User;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/admin/edit-user")
@ServletSecurity(@HttpConstraint(rolesAllowed = {"ADMIN"}))
public class EditUserServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accNum = request.getParameter("accountNumber");
        Account account = accountService.getAccountByNumber(accNum);
        User user = account.getUser();

        request.setAttribute("account", account);
        request.setAttribute("user", user);
        request.getRequestDispatcher("/admin/edit_user.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accNum = request.getParameter("accountNumber");
        String username = request.getParameter("username");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        String mobile = request.getParameter("mobileNumber");
        String status = request.getParameter("status");
        String type = request.getParameter("accountType");
        String rateStr = request.getParameter("interestRate");

        try {
            accountService.adminUpdateUserAccount(accNum, username, firstName, lastName, mobile, status, type, new BigDecimal(rateStr));
            request.setAttribute("message", "✅ User and Account updated successfully.");
        } catch (Exception e) {
            request.setAttribute("error", "❌ Error: " + e.getMessage());
        }

        doGet(request, response); // reload updated data
    }
}

