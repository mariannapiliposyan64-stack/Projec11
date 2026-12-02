package org.example.models.request;

/**
 * Corresponds to OpenAPI AccountRequest used by POST /users/login.
 */
public class LoginRequest {
    private String email;    // required
    private String password; // required

    public LoginRequest() {
    }

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
