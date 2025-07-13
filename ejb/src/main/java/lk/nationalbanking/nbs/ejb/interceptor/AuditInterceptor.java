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

        for (Object param : ic.getParameters()) {
            if (param instanceof TransferDetails) {
                TransferDetails details = (TransferDetails) param;
                if (details.getSchedulerUsername() != null) {
                    username = details.getSchedulerUsername();
                }
            }
        }

        String methodName = ic.getMethod().getName();

        switch (methodName) {
            case "transferFunds":
                auditAction = AuditAction.MANUAL_TRANSACTION;
                if (username == null)
                    username = securityContext.getCallerPrincipal() != null
                            ? securityContext.getCallerPrincipal().getName() : "ANONYMOUS";
                break;

            case "transferFundsSystem":
                auditAction = AuditAction.SCHEDULED_TRANSACTION;
                break;

            case "creditInterest":
                auditAction = AuditAction.INTEREST_CREDIT;
                break;

            case "login":
                auditAction = AuditAction.LOGIN;
                if (username == null)
                    username = securityContext.getCallerPrincipal() != null
                            ? securityContext.getCallerPrincipal().getName() : "ANONYMOUS";
                break;

            case "logout":
                auditAction = AuditAction.LOGOUT;
                if (username == null)
                    username = securityContext.getCallerPrincipal() != null
                            ? securityContext.getCallerPrincipal().getName() : "ANONYMOUS";
                break;

            default:
                return ic.proceed(); // skip audit for other methods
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
