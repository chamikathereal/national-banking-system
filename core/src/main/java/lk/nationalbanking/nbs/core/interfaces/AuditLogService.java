package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Remote;

import java.time.LocalDateTime;

@Remote
public interface AuditLogService {
    void log(String username, String action, String outcome, String details, LocalDateTime timestamp);
}
