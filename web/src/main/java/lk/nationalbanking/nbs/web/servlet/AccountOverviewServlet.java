package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.ejb.service.AccountServiceBean;

import java.io.IOException;
import java.util.List;

@WebServlet("/user/accountOverview")
public class AccountOverviewServlet extends HttpServlet {

    @Inject
    private AccountServiceBean accountService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getUserPrincipal().getName();
        List<Account> accounts = accountService.getAccountsForUser(username);
        System.out.println("Current user: " + username);
        request.setAttribute("accounts", accounts);
        System.out.println("Accounts found: " + accounts.size());
        request.getRequestDispatcher("/user/account_overview.jsp").forward(request, response);
    }
}

