package lk.nationalbanking.nbs.security;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.security.enterprise.credential.UsernamePasswordCredential;
import jakarta.security.enterprise.identitystore.CredentialValidationResult;
import jakarta.security.enterprise.identitystore.IdentityStore;
import lk.nationalbanking.nbs.ejb.service.UserServiceBean;

import java.util.Set;

@ApplicationScoped
public class AppIdentityStore implements IdentityStore {

    @Inject
    private UserServiceBean userService; // EJB for user validation

    @Override
    public CredentialValidationResult validate(jakarta.security.enterprise.credential.Credential credential) {
        if (credential instanceof UsernamePasswordCredential) {
            UsernamePasswordCredential upc = (UsernamePasswordCredential) credential;
            // Validate credentials via the UserServiceBean (checks DB)
            if (userService.validate(upc.getCaller(), upc.getPasswordAsString())) {
                Set<String> roles = userService.getRoles(upc.getCaller());
                return new CredentialValidationResult(upc.getCaller(), roles);
            }
        }
        return CredentialValidationResult.INVALID_RESULT;
    }
}
