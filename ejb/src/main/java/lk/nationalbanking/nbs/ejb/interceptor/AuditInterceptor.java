package lk.nationalbanking.nbs.ejb.interceptor;

import jakarta.annotation.Priority;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.security.enterprise.SecurityContext;
import jakarta.ws.rs.Priorities;
import lk.nationalbanking.nbs.core.interfaces.AuditLogService;
import lk.nationalbanking.nbs.core.util.AuditContext;
import lk.nationalbanking.nbs.ejb.annotation.Audit;

import java.time.LocalDateTime;

@Interceptor
@Audit
@Priority(Interceptor.Priority.APPLICATION)
public class AuditInterceptor {

    @Inject
    private AuditLogService auditLogService;

    @Inject
    private SecurityContext securityContext;

    @AroundInvoke
    public Object audit(InvocationContext ic) throws Exception {
        System.out.println("AuditInterceptor is called");

        String username = securityContext.getCallerPrincipal().getName();
        String action = "TRANSACTION"; // static for all actions, or map method name to your labels
        LocalDateTime timestamp = LocalDateTime.now();

        try {
            Object result = ic.proceed();
            String details = AuditContext.getDetails();
            auditLogService.log(username, action, "SUCCESS", details != null ? details : "Method executed successfully", timestamp);
            return result;
        } catch (Exception ex) {
            String details = AuditContext.getDetails();
            auditLogService.log(username, action, "FAILURE", details != null ? details : ex.getMessage(), timestamp);
            throw ex;
        } finally {
            AuditContext.clear();
        }
    }
}

