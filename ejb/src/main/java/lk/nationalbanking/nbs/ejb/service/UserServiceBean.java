package lk.nationalbanking.nbs.ejb.service;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.nationalbanking.nbs.core.interfaces.UserService;
import lk.nationalbanking.nbs.core.model.User;

import java.util.Set;

@Stateless
public class UserServiceBean implements UserService {

    @PersistenceContext
    private EntityManager em;

    @Override
    public boolean validate(String username, String password) {
        User user = em.find(User.class, username);
        return user != null && user.getPassword() != null && user.getPassword().equals(password);
    }

    @Override
    public Set<String> getRoles(String username) {
        User user = em.find(User.class, username);
        return user != null && user.getRoles() != null ? user.getRoles() : Set.of();
    }
}
