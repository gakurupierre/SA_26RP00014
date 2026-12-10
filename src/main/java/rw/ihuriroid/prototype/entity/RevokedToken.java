
package rw.ihuriroid.prototype.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "revoked_tokens")
public class RevokedToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String tokenId;

    @Column(nullable = false)
    private LocalDateTime revokedAt;

    public RevokedToken() {
    }

    public RevokedToken(String tokenId) {
        this.tokenId = tokenId;
        this.revokedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTokenId() {
        return tokenId;
    }

    public LocalDateTime getRevokedAt() {
        return revokedAt;
    }
}
