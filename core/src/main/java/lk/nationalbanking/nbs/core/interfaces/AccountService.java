package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.AuditLog;
import lk.nationalbanking.nbs.core.model.User;

import java.math.BigDecimal;
import java.util.List;

@Remote
public interface AccountService {
    List<Account> getAccountsForUser(String username);
    User getUserByUsername(String username);
    Account getAccountByNumber(String accountNumber);
    User getOrCreateUser(String username, String defaultPassword, String role, String firstName, String lastName, String mobileNumber, String accountNumber);
    String getNextAccountNumber();
    void createAccount(Account account);
    void updateUserProfile(String username, String mobileNumber, String password);
    List<User> getAllUsersWithAccounts();
    void adminUpdateUserAccount(String accountNumber, String username, String firstName, String lastName,
                                String mobileNumber, String status, String accountType, BigDecimal interestRate);
    void updateDailyAccountBalances();
    List<AuditLog> getAllAuditLogs();
}
