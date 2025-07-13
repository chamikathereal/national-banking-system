package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;
import lk.nationalbanking.nbs.core.model.Account;

import java.util.List;

@Remote
public interface AccountService {
    List<Account> getAccountsForUser(String username);
    Account getAccountByNumber(String accountNumber);
    void registerNewUser(String username, String password, String role);
    void createAccount(Account account);
}
