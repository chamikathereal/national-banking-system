package lk.nationalbanking.nbs.ejb.interceptor;

import jakarta.annotation.Priority;
import jakarta.ejb.EJB;
import jakarta.inject.Inject;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;
import jakarta.ejb.SessionContext;
import jakarta.annotation.Resource;
import lk.nationalbanking.nbs.core.interfaces.AuditLogService;
import lk.nationalbanking.nbs.ejb.annotation.Logging;
import lk.nationalbanking.nbs.ejb.service.AuditLogServiceBean;

@Logging
@Interceptor
@Priority(Interceptor.Priority.APPLICATION)
public class LoggingInterceptor {

    @EJB
    private AuditLogService auditLogService;

    @Resource
    private SessionContext sessionContext; // Injects the EJB context for user info

    @AroundInvoke
    public Object logMethod(InvocationContext ctx) throws Exception {
        String user = getCurrentUser(); // Fetches the current user's name
        String action = ctx.getMethod().getName();
        String outcome = "SUCCESS";
        String details = "";

        try {
            Object result = ctx.proceed();
            return result;
        } catch (Exception e) {
            outcome = "FAILURE";
            details = e.getMessage();
            throw e;
        } finally {
            //auditLogService.log(user, action, outcome, details);
        }
    }

    // Helper to get the current user's username from the EJB context
    private String getCurrentUser() {
        if (sessionContext != null && sessionContext.getCallerPrincipal() != null) {
            return sessionContext.getCallerPrincipal().getName();
        }
        return "anonymous";
    }
}
