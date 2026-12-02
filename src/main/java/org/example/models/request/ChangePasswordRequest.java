package org.example.models.request;

public class ChangePasswordRequest {
    private String currentPassword;         // JSON: current_password
    private String newPassword;             // JSON: new_password
    private String newPasswordConfirmation; // JSON: new_password_confirmation

    public ChangePasswordRequest() {
    }

    public ChangePasswordRequest(String currentPassword, String newPassword, String newPasswordConfirmation) {
        this.currentPassword = currentPassword;
        this.newPassword = newPassword;
        this.newPasswordConfirmation = newPasswordConfirmation;
    }

    public String getCurrentPassword() { return currentPassword; }
    public void setCurrentPassword(String currentPassword) { this.currentPassword = currentPassword; }

    public String getNewPassword() { return newPassword; }
    public void setNewPassword(String newPassword) { this.newPassword = newPassword; }

    public String getNewPasswordConfirmation() { return newPasswordConfirmation; }
    public void setNewPasswordConfirmation(String newPasswordConfirmation) { this.newPasswordConfirmation = newPasswordConfirmation; }
}
