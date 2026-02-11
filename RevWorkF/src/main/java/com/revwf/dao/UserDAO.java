package com.revwf.dao;

import com.revwf.config.DatabaseConfig;
import com.revwf.model.User;
import com.revwf.model.UserRole;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    private final DatabaseConfig dbConfig = DatabaseConfig.getInstance();

    // LOGIN AUTHENTICATION
    public User authenticate(String employeeCode, String passwordHash) {

        String sql = """
            SELECT user_id, employee_id, email, password_hash, role, is_active
            FROM users
            WHERE employee_id = ? AND password_hash = ? AND is_active = 1
        """;

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, employeeCode);
            stmt.setString(2, passwordHash);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setUserId(rs.getInt("user_id"));
                    user.setEmployeeId(rs.getString("employee_id"));
                    user.setEmail(rs.getString("email"));
                    user.setPasswordHash(rs.getString("password_hash"));
                    user.setRole(UserRole.valueOf(rs.getString("role"))); // FIXED
                    user.setActive(rs.getInt("is_active") == 1);
                    return user;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // CREATE USER
    public boolean createUser(User user) {

        String sql = """
            INSERT INTO users (employee_id, email, password_hash, role, is_active)
            VALUES (?, ?, ?, ?, 1)
        """;

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getEmployeeId());
            stmt.setString(2, user.getEmail());
            stmt.setString(3, user.getPasswordHash());
            stmt.setString(4, user.getRole().name());

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // CHECK EMPLOYEE CODE EXISTS
    public boolean employeeCodeExists(String employeeCode) {

        String sql = "SELECT 1 FROM users WHERE employee_id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, employeeCode);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // GET USER BY EMPLOYEE CODE
    public User getUserByEmployeeCode(String employeeCode) {

        String sql = "SELECT * FROM users WHERE employee_id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, employeeCode);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setUserId(rs.getInt("user_id"));
                    user.setEmployeeId(rs.getString("employee_id"));
                    user.setEmail(rs.getString("email"));
                    user.setPasswordHash(rs.getString("password_hash"));
                    user.setRole(UserRole.valueOf(rs.getString("role")));
                    user.setActive(rs.getInt("is_active") == 1);
                    return user;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // CHANGE PASSWORD
    public boolean changePassword(int userId, String newPasswordHash) {

        String sql = "UPDATE users SET password_hash = ? WHERE user_id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newPasswordHash);
            stmt.setInt(2, userId);

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // DEACTIVATE USER
    public boolean deactivateUser(int userId) {
        return updateUserStatus(userId, false);
    }

    // REACTIVATE USER
    public boolean reactivateUser(int userId) {
        return updateUserStatus(userId, true);
    }

    private boolean updateUserStatus(int userId, boolean active) {

        String sql = "UPDATE users SET is_active = ? WHERE user_id = ?";

        try (Connection conn = dbConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, active ? 1 : 0);
            stmt.setInt(2, userId);

            return stmt.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
