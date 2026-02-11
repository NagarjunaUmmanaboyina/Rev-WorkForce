package com.revwf.service;

import org.junit.Before;
import org.junit.Test;
import com.revwf.model.UserRole;

import static org.junit.Assert.*;

public class AuthServiceTest {

    private AuthService authService;

    @Before
    public void setUp() {
        authService = new AuthService();
    }

    @Test
    public void testLoginWithValidCredentials() {
        boolean result = authService.login("ADMIN001", "admin123");

        assertTrue(result);
        assertTrue(authService.isLoggedIn());
        assertNotNull(authService.getCurrentUser());
        assertEquals(UserRole.ADMIN, authService.getCurrentUser().getRole());
    }

    @Test
    public void testLoginWithInvalidCredentials() {
        boolean result = authService.login("INVALID", "wrongpassword");

        assertFalse(result);
        assertFalse(authService.isLoggedIn());
        assertNull(authService.getCurrentUser());
    }

    @Test
    public void testLoginWithEmptyCredentials() {
        boolean result = authService.login("", "");

        assertFalse(result);
        assertFalse(authService.isLoggedIn());
    }

    @Test
    public void testLoginWithNullCredentials() {
        boolean result = authService.login(null, null);

        assertFalse(result);
        assertFalse(authService.isLoggedIn());
    }

    @Test
    public void testLogout() {
        authService.login("ADMIN001", "admin123");

        assertTrue(authService.isLoggedIn());

        authService.logout();

        assertFalse(authService.isLoggedIn());
        assertNull(authService.getCurrentUser());
    }

    @Test
    public void testRoleChecking() {
        authService.login("ADMIN001", "admin123");

        assertTrue(authService.isAdmin());
        assertTrue(authService.hasRole(UserRole.ADMIN));
        assertFalse(authService.isManager());
        assertFalse(authService.isEmployee());
    }

    @Test
    public void testSessionInfo() {
        String sessionInfo = authService.getSessionInfo();
        assertEquals("Not logged in", sessionInfo);

        authService.login("ADMIN001", "admin123");

        sessionInfo = authService.getSessionInfo();
        assertTrue(sessionInfo.contains("ADMIN001"));
        assertTrue(sessionInfo.contains("ADMIN"));
    }

    @Test
    public void testChangePasswordWithoutLogin() {
        boolean result = authService.changePassword("oldpass", "newpass");

        assertFalse(result);
    }

    @Test
    public void testMultipleLoginAttempts() {
        boolean result1 = authService.login("ADMIN001", "admin123");
        assertTrue(result1);

        boolean result2 = authService.login("ADMIN001", "admin123");
        assertTrue(result2);

        assertTrue(authService.isLoggedIn());
    }

    @Test
    public void testInitialLoginState() {
        assertFalse(authService.isLoggedIn());
        assertNull(authService.getCurrentUser());
    }

    @Test
    public void testRoleCheckingWithoutLogin() {
        assertFalse(authService.isAdmin());
        assertFalse(authService.isManager());
        assertFalse(authService.isEmployee());
        assertFalse(authService.hasRole(UserRole.ADMIN));
    }
}
