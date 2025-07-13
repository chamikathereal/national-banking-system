package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.nationalbanking.nbs.core.enums.AccountType;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/admin/create-account")
public class CreateAccountServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @PersistenceContext
    private EntityManager em;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("/admin/create_account.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String accountNumber = request.getParameter("accountNumber");
            BigDecimal balance = new BigDecimal(request.getParameter("balance"));
            BigDecimal interestRate = new BigDecimal(request.getParameter("interestRate"));
            String status = request.getParameter("status");
            AccountType accountType = AccountType.valueOf(request.getParameter("accountType"));
            String username = request.getParameter("username");
            String role = request.getParameter("role"); // ✅ NEW: get role from form

            User user;
            try {
                user = em.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
                        .setParameter("username", username)
                        .getSingleResult();
            } catch (jakarta.persistence.NoResultException e) {
                // ✅ Updated to include role
                accountService.registerNewUser(username, "123", role); // default password
                user = em.createQuery("SELECT u FROM User u WHERE u.username = :username", User.class)
                        .setParameter("username", username)
                        .getSingleResult();
            }

            List<Account> existingAccounts = em.createQuery(
                            "SELECT a FROM Account a WHERE a.user.username = :username", Account.class)
                    .setParameter("username", username)
                    .getResultList();

            boolean hasSavings = false;
            boolean hasCurrent = false;

            for (Account acc : existingAccounts) {
                if (acc.getAccountType() == AccountType.SAVINGS) {
                    hasSavings = true;
                } else if (acc.getAccountType() == AccountType.CURRENT) {
                    hasCurrent = true;
                }
            }

            if ((accountType == AccountType.SAVINGS && hasSavings) ||
                    (accountType == AccountType.CURRENT && hasCurrent)) {
                request.setAttribute("error", "❌ This user already has a " + accountType + " account.");
            } else {
                Account account = new Account();
                account.setAccountNumber(accountNumber);
                account.setBalance(balance);
                account.setInterestRate(interestRate);
                account.setStatus(status);
                account.setAccountType(accountType);
                account.setUser(user);

                accountService.createAccount(account);
                request.setAttribute("message", "✅ Account created successfully!");
            }

        } catch (Exception e) {
            request.setAttribute("error", "❌ Error creating account: " + e.getMessage());
            e.printStackTrace();
        }

        request.getRequestDispatcher("/admin/create_account.jsp").forward(request, response);
    }
}
