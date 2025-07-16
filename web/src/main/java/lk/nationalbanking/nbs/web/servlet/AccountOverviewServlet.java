package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.User;

import java.io.IOException;
import java.util.List;

@WebServlet("/user/account-overview")
public class AccountOverviewServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getUserPrincipal().getName();
        List<Account> accounts = accountService.getAccountsForUser(username);
        User user = accountService.getUserByUsername(username);

        request.setAttribute("user", user);
        request.setAttribute("accounts", accounts);
        request.getRequestDispatcher("/user/account_overview.jsp").forward(request, response);
    }
}

