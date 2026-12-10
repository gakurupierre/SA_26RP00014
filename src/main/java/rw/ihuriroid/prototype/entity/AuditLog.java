
package rw.ihuriroid.prototype.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "audit_logs")
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    private String userEmail;

    @Column(nullable = false)
    private String event;

    @Column(nullable = false)
    private String result;

    public AuditLog() {
    }

    public AuditLog(String userEmail, String event, String result) {
        this.timestamp = LocalDateTime.now();
        this.userEmail = userEmail;
        this.event = event;
        this.result = result;
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getEvent() {
        return event;
    }

    public String getResult() {
        return result;
    }
}
