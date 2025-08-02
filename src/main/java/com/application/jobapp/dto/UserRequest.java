package com.application.jobapp.dto;


public class UserRequest {

    private String username;
    private String email;
    private int number;
    private String password;  // Include only for registration
    private String role;

    // Getters and Setters
    public String getUsername() { return username; }

    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public int getNumber() { return number; }

    public void setNumber(int number) { this.number = number; }

    public String getPassword() { return password; }

    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }

    public void setRole(String role) { this.role = role; }
}
