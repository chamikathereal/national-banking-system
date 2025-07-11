package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Local;
import jakarta.ejb.Remote;
import lk.nationalbanking.nbs.core.enums.AuditAction;

import java.time.LocalDateTime;

@Local
public interface AuditLogService {
    void log(String username, AuditAction action, String outcome, String details, LocalDateTime timestamp);
}
