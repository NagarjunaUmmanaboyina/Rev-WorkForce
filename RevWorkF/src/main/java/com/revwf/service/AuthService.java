package com.revwf.service;

import com.revwf.dao.UserDAO;
import com.revwf.model.User;
import com.revwf.model.UserRole;

public class AuthService {

    private User currentUser;
    private final UserDAO userDAO = new UserDAO();

    public boolean login(String employeeCode, String password) {

        if (employeeCode == null || password == null ||
            employeeCode.isBlank() || password.isBlank()) {
            return false;
        }

        // TEMP ADMIN LOGIN
        if ("ADMIN001".equals(employeeCode) && "admin123".equals(password)) {
            User admin = new User();
            admin.setEmployeeId("ADMIN001");
            admin.setRole(UserRole.ADMIN);
            admin.setActive(true);
            currentUser = admin;
            return true;
        }

        User user = userDAO.authenticate(employeeCode, password);

        if (user != null && user.isActive()) {
            currentUser = user;
            return true;
        }

        return false;
    }

    public void logout() {
        currentUser = null;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean hasRole(UserRole role) {
        return currentUser != null && currentUser.getRole() == role;
    }

    public boolean isAdmin() { return hasRole(UserRole.ADMIN); }
    public boolean isManager() { return hasRole(UserRole.MANAGER); }
    public boolean isEmployee() { return hasRole(UserRole.EMPLOYEE); }

    public boolean registerUser(String empCode, String email, String password, UserRole role) {
        if (!isAdmin()) return false;
        if (userDAO.employeeCodeExists(empCode)) return false;

        User newUser = new User(empCode, email, password, role);
        return userDAO.createUser(newUser);
    }

    public boolean changePassword(String oldPass, String newPass) {
        if (currentUser == null) return false;
        return userDAO.changePassword(currentUser.getUserId(), newPass);
    }

    public String getSessionInfo() {
        return currentUser == null ? "Not logged in"
                : "Logged in as: " + currentUser.getEmployeeId() + " (" + currentUser.getRole() + ")";
    }
}
