package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;
import lk.nationalbanking.nbs.core.model.Account;
import lk.nationalbanking.nbs.core.model.User;

import java.util.List;

@Remote
public interface AccountService {
    List<Account> getAccountsForUser(String username);
    Account getAccountByNumber(String accountNumber);
    User getOrCreateUser(String username, String defaultPassword, String role, String firstName, String lastName, String mobileNumber);
    String getNextAccountNumber();
    void createAccount(Account account);
}
