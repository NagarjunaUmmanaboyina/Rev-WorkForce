package com.revwf.model;

import java.sql.Timestamp;

public class User {

    private int userId;
    private String employeeId;
    private String email;
    private String passwordHash;
    private UserRole role;
    private boolean isActive;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public User() {}

    public User(String employeeId, String email, String passwordHash, UserRole role) {
        this.employeeId = employeeId;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.isActive = true;
    }

    public User(String employeeId, String role) {
        this.employeeId = employeeId;
        this.role = UserRole.valueOf(role);
        this.isActive = true;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
