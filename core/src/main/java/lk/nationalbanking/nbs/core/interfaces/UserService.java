package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;

import java.util.Set;

@Remote
public interface UserService {
    boolean validate(String username, String password);
    Set<String> getRoles(String username);
}
