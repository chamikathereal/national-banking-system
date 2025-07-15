package lk.nationalbanking.nbs.core.mail;

import jakarta.mail.Message;
import jakarta.mail.internet.InternetAddress;

public class LoginDetailsMail extends Mailable {
    private String to;
    private String firstName;
    private String lastName;
    private String accountNumber;
    private String password;

    public LoginDetailsMail(String to, String firstName, String lastName, String accountNumber, String password) {
        this.to = to;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountNumber = accountNumber;
        this.password = password;
    }

    @Override
    public void build(Message message) throws Exception {
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
        message.setSubject("Welcome to National Bank");

        String fullName = firstName + " " + lastName;

        // ✅ Use StringBuilder for HTML body (Java 11 safe)
        StringBuilder html = new StringBuilder();
        html.append("<html><body style=\"font-family: Arial, sans-serif; line-height: 1.6; color: #333;\">")
                .append("<h2>Welcome to National Bank, ").append(fullName).append("!</h2>")
                .append("<p>We're excited to have you on board. Your account has been successfully created.</p>")
                .append("<h3>Your Account Details:</h3>")
                .append("<ul>")
                .append("<li><strong>Account Number:</strong> ").append(accountNumber).append("</li>")
                .append("<li><strong>Email:</strong> ").append(to).append("</li>")
                .append("<li><strong>Temporary Password:</strong> ").append(password).append("</li>")
                .append("</ul>")
                .append("<p>Please use the following link to log in:</p>")
                .append("<p><a href=\"http://localhost:8080/national-bank/login\">Login to Your Account</a></p>")
                .append("<p><strong>Important:</strong> For security reasons, please update your password immediately using the link below:</p>")
                .append("<p><a href=\"http://localhost:8080/national-bank/user/edit-profile\">Update Your Password</a></p>")
                .append("<br/><p>Thank you,<br/>National Bank Team</p>")
                .append("</body></html>");

        message.setContent(html.toString(), "text/html; charset=utf-8");
    }
}
