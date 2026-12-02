package org.example.models.request;

public class TotpVerifyRequest {
    private String accessToken; // JSON: access_token
    private String totp;        // 6-digit TOTP code

    public TotpVerifyRequest() {
    }

    public TotpVerifyRequest(String accessToken, String totp) {
        this.accessToken = accessToken;
        this.totp = totp;
    }

    public String getAccessToken() { return accessToken; }
    public void setAccessToken(String accessToken) { this.accessToken = accessToken; }

    public String getTotp() { return totp; }
    public void setTotp(String totp) { this.totp = totp; }
}
