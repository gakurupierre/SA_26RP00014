
package rw.ihuriroid.prototype.service;

import java.util.List;

import org.springframework.stereotype.Service;

import rw.ihuriroid.prototype.entity.AuditLog;
import rw.ihuriroid.prototype.repository.AuditLogRepository;

@Service
public class AuditService {

    private final AuditLogRepository auditLogRepository;

    public AuditService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void record(String email, String event, String result) {
        auditLogRepository.save(new AuditLog(email, event, result));
    }

    public List<AuditLog> getAllLogs() {
        return auditLogRepository.findAllByOrderByTimestampDesc();
    }
}
