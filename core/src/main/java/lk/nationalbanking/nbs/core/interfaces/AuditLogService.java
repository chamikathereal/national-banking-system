package lk.nationalbanking.nbs.core.interfaces;

import jakarta.ejb.Local;
import jakarta.ejb.Remote;

import java.time.LocalDateTime;

@Local
public interface AuditLogService {
    void log(String username, String action, String outcome, String details, LocalDateTime timestamp);
}
