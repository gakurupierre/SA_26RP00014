
package rw.ihuriroid.prototype.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rw.ihuriroid.prototype.entity.AuditLog;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {

    List<AuditLog> findAllByOrderByTimestampDesc();
}
