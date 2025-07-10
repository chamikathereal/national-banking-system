package lk.nationalbanking.nbs.security;

import jakarta.ejb.EJB;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.security.enterprise.identitystore.CredentialValidationResult;
import jakarta.security.enterprise.identitystore.IdentityStore;
import lk.nationalbanking.nbs.core.interfaces.UserService;

import java.util.Set;

@ApplicationScoped
public class AppIdentityStore implements IdentityStore {

    @EJB // EJB for user validation
    private UserService userService;

    @Override
    public CredentialValidationResult validate(jakarta.security.enterprise.credential.Credential credential) {
        if (credential instanceof UsernamePasswordCredential) {
            UsernamePasswordCredential upc = (UsernamePasswordCredential) credential;
            // Validate credentials via the UserServiceBean (checks DB)
            if (userService.validate(upc.getCaller(), upc.getPasswordAsString())) {
                Set<String> roles = userService.getRoles(upc.getCaller());
                System.out.println("Roles assigned to user: " + roles);

                return new CredentialValidationResult(upc.getCaller(), roles);
            }
        }
        return CredentialValidationResult.INVALID_RESULT;
    }
}
