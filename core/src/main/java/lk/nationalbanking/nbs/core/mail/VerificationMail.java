package lk.nationalbanking.nbs.core.mail;

import jakarta.mail.Message;
import jakarta.mail.internet.InternetAddress;

import java.util.Base64;

public class VerificationMail extends Mailable{
    private String to;
    private String firstName;
    private String lastName;
    private String accountNumber;
    private String password;

    public VerificationMail(String to, String firstName, String lastName, String accountNumber, String password) {
        this.to = to;
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountNumber = accountNumber;
        this.password = password;
    }

    @Override
    public void build(Message message) throws Exception {
        message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
        message.setSubject("Verification Mail");
        System.out.println("Verification Mail");
        String encode = Base64.getEncoder().encodeToString(to.getBytes());

        System.out.println("encode: " + encode);

        String link = "http://localhost:8080/j2ee-example/verify?id="+"&vc="+to + firstName + lastName + accountNumber + password;

        //
        //message.setText("Hello Dev, your verification code is " + verificationCode);
        message.setContent(link, "text/html; charset=utf-8");
    }
}
