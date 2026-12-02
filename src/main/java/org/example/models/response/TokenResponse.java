package org.example.models.response;

public class TokenResponse {
    private String accessToken; // JSON: access_token
    private String tokenType;   // JSON: token_type
    private Number expiresIn;   // JSON: expires_in

    public TokenResponse() {
    }

    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }

    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }

    public Number getExpiresIn() { return expiresIn; }
    public void setExpiresIn(Number expiresIn) { this.expiresIn = expiresIn; }
}
