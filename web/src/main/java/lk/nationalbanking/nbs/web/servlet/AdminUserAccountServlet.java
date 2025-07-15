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
import lk.nationalbanking.nbs.core.interfaces.TransactionService;
import lk.nationalbanking.nbs.core.model.User;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/user-accounts")
@ServletSecurity(@HttpConstraint(rolesAllowed = {"ADMIN"}))
public class AdminUserAccountServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @EJB
    private TransactionService transactionService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<User> users = accountService.getAllUsersWithAccounts();
        request.setAttribute("users", users);
        request.getRequestDispatcher("/admin/user_accounts.jsp").forward(request, response);
    }
}

