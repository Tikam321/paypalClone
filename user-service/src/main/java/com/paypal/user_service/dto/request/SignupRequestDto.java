package com.paypal.user_service.dto.request;

public class SignupRequestDto {
    private String userName;
    private String password;
    private String adminKey;
    private String role;

    private String email;

    public SignupRequestDto() {
    }

    public SignupRequestDto(String userName, String password, String adminKey, String email,String role) {
        this.userName = userName;
        this.password = password;
        this.adminKey = adminKey;
        this.email = email;
        this.role = role;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAdminKey() {
        return adminKey;
    }

    public void setAdminKey(String adminKey) {
        this.adminKey = adminKey;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
