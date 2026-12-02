package org.example.models.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class TotpSetupResponse {
    private String secret;
    @JsonProperty("qrCodeUrl")
    private String qrCodeUrl;

    public TotpSetupResponse() {
    }

    public String getSecret() { return secret; }
    public void setSecret(String secret) { this.secret = secret; }

    @JsonProperty("qrCodeUrl")
    public String getQrCodeUrl() { return qrCodeUrl; }
    @JsonProperty("qrCodeUrl")
    public void setQrCodeUrl(String qrCodeUrl) { this.qrCodeUrl = qrCodeUrl; }
}
