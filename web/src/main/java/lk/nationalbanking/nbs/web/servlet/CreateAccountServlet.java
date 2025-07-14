package lk.nationalbanking.nbs.web.servlet;

import jakarta.ejb.EJB;
import jakarta.persistence.NoResultException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import lk.nationalbanking.nbs.core.enums.AccountType;
import lk.nationalbanking.nbs.core.interfaces.AccountService;
import lk.nationalbanking.nbs.core.mail.VerificationMail;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.User;
import lk.nationalbanking.nbs.core.provider.MailServiceProvider;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet("/admin/create-account")
public class CreateAccountServlet extends HttpServlet {

    @EJB
    private AccountService accountService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String nextAccountNumber = accountService.getNextAccountNumber(); // ✅ NEW
        request.setAttribute("nextAccountNumber", nextAccountNumber);     // ✅ NEW
        request.getRequestDispatcher("/admin/create_account.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {
            String firstName = request.getParameter("firstName");
            String lastName = request.getParameter("lastName");
            String mobileNumber = request.getParameter("mobileNumber");
            String accountNumber = request.getParameter("accountNumber");
            BigDecimal balance = new BigDecimal(request.getParameter("balance"));
            BigDecimal interestRate = new BigDecimal(request.getParameter("interestRate"));
            String status = request.getParameter("status");
            AccountType accountType = AccountType.valueOf(request.getParameter("accountType"));
            String username = request.getParameter("username");
            String role = request.getParameter("role");

            // ✅ Get or create the user
            User user = accountService.getOrCreateUser(username, "123", role, firstName, lastName, mobileNumber);

            // ✅ Check if the account number already exists
            Account existingAccount = accountService.getAccountByNumber(accountNumber);
            if (existingAccount != null) {
                request.setAttribute("error", "❌ Account number already exists. Please use a unique account number.");
            } else {
                Account account = new Account();
                account.setAccountNumber(accountNumber);
                account.setBalance(balance);
                account.setInterestRate(interestRate);
                account.setStatus(status);
                account.setAccountType(accountType);
                account.setUser(user);

                accountService.createAccount(account);
                VerificationMail mail = new VerificationMail(username, firstName,lastName,accountNumber,"123");
                MailServiceProvider.getInstance().sendMail(mail);
                request.setAttribute("message", "✅ Account created successfully!");

            }

        } catch (Exception e) {
            request.setAttribute("error", "❌ Error creating account: " + e.getMessage());
            e.printStackTrace();
        }

        request.getRequestDispatcher("/admin/create_account.jsp").forward(request, response);
    }


}
