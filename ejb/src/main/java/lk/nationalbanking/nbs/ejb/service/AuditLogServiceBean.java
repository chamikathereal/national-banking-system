package lk.nationalbanking.nbs.ejb.service;

import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lk.nationalbanking.nbs.core.enums.AuditAction;
import lk.nationalbanking.nbs.core.interfaces.AuditLogService;
import lk.nationalbanking.nbs.core.model.AuditLog;

import java.time.LocalDateTime;

@Stateless
public class AuditLogServiceBean implements AuditLogService {

    @PersistenceContext
    private EntityManager em;

    @Override
    @TransactionAttribute(TransactionAttributeType.REQUIRES_NEW)
    public void log(String username, AuditAction action, String outcome, String details, LocalDateTime timestamp) {
        AuditLog log = new AuditLog();
        log.setUsername(username);
        log.setAction(action.getLabel());
        log.setOutcome(outcome);
        log.setDetails(details);
        log.setTimestamp(timestamp);
        em.persist(log);

        System.out.println("AuditLogServiceBean: " +
                "Username: " + log.getUsername() + " " +
                "Action: " + log.getAction() + " " +
                "Outcome: " + log.getOutcome() + " " +
                "Details: " + log.getDetails() + " " +
                "Timestamp: " + log.getTimestamp());
    }
}

