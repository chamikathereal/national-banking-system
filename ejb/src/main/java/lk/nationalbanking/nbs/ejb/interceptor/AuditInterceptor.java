package lk.nationalbanking.nbs.ejb.interceptor;

import jakarta.annotation.Priority;
import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.security.enterprise.SecurityContext;
import lk.nationalbanking.nbs.core.enums.AuditAction;
import lk.nationalbanking.nbs.core.interfaces.AuditLogService;
import lk.nationalbanking.nbs.core.model.TransferDetails;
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
        AuditAction auditAction = null;
        String username = null;
        boolean isScheduled = false;

        for (Object param : ic.getParameters()) {
            if (param instanceof TransferDetails) {
                TransferDetails details = (TransferDetails) param;
                if (details.getSchedulerUsername() != null) {
                    isScheduled = true;
                    username = details.getSchedulerUsername(); // ✅ Now this line will run
                    break;
                }
            }
        }

        if (isScheduled) {
            auditAction = AuditAction.SCHEDULED_TRANSACTION;
        } else if ("transferFunds".equals(ic.getMethod().getName())) {
            auditAction = AuditAction.MANUAL_TRANSACTION;
            username = securityContext.getCallerPrincipal() != null ? securityContext.getCallerPrincipal().getName() : "ANONYMOUS";
        } else if ("login".equalsIgnoreCase(ic.getMethod().getName())) {
            auditAction = AuditAction.LOGIN;
            username = securityContext.getCallerPrincipal() != null ? securityContext.getCallerPrincipal().getName() : "ANONYMOUS";
        } else if ("logout".equalsIgnoreCase(ic.getMethod().getName())) {
            auditAction = AuditAction.LOGOUT;
            username = securityContext.getCallerPrincipal() != null ? securityContext.getCallerPrincipal().getName() : "ANONYMOUS";
        } else {
            return ic.proceed();
        }

        LocalDateTime timestamp = LocalDateTime.now();

        try {
            Object result = ic.proceed();
            String details = AuditContext.getDetails();
            auditLogService.log(username, auditAction, "SUCCESS", details != null ? details : "Method executed successfully", timestamp);
            return result;
        } catch (Exception ex) {
            String details = AuditContext.getDetails();
            auditLogService.log(username, auditAction, "FAILURE", details != null ? details : ex.getMessage(), timestamp);
            throw ex;
        } finally {
            AuditContext.clear();
        }
    }
}
