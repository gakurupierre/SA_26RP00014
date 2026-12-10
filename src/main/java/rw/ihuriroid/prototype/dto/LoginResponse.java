
package rw.ihuriroid.prototype.dto;

import java.time.Instant;

public class LoginResponse {

    private String accessToken;
    private String tokenType;
    private Instant expiresAt;

    public LoginResponse(String accessToken, Instant expiresAt) {
        this.accessToken = accessToken;
        this.tokenType = "Bearer";
        this.expiresAt = expiresAt;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public String getTokenType() {
        return tokenType;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }
}
