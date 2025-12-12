package com.example.qualitywash.dto;

public class ResetPasswordRequest {
    private String email;
    private String run;
    private String newPassword;

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRun() { return run; }
    public void setRun(String run) { this.run = run; }
    public String getNewPassword() { return newPassword; }
    public void setNewPassword(String newPassword) { this.newPassword = newPassword; }
}