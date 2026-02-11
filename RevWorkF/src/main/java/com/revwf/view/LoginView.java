package com.revwf.view;

import com.revwf.service.AuthService;
import java.util.Scanner;

public class LoginView {

    private final Scanner scanner;
    private final AuthService authService;

    public LoginView() {
        this.scanner = new Scanner(System.in);
        this.authService = new AuthService();
    }

    /**
     * Login screen
     */
    public boolean showLoginScreen() {
        displayWelcomeMessage();

        int attempts = 0;
        final int maxAttempts = 3;

        while (attempts < maxAttempts) {
            System.out.println("\n==============================");
            System.out.println("LOGIN");
            System.out.println("==============================");

            System.out.print("Employee ID: ");
            String employeeId = scanner.nextLine().trim();

            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            if (employeeId.isEmpty() || password.isEmpty()) {
                System.out.println("❌ Employee ID and Password cannot be empty!");
                continue;
            }

            if (authService.login(employeeId, password)) {
                System.out.println("\n✅ Login successful!");
                System.out.println("Welcome, " + authService.getCurrentUser().getEmployeeId());
                return true;
            } else {
                attempts++;
                System.out.println("❌ Invalid credentials. Attempts left: " + (maxAttempts - attempts));
            }
        }

        System.out.println("❌ Maximum login attempts exceeded.");
        return false;
    }

    /**
     * Main Menu
     */
    public void showMainMenu() {
        while (authService.isLoggedIn()) {
            System.out.println("\n==============================");
            System.out.println("MAIN MENU");
            System.out.println("==============================");
            System.out.println("1. Dashboard");
            System.out.println("2. Logout");
            System.out.println("==============================");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();

            // Safe validation (NO InputValidator)
            if (!choice.matches("[1-2]")) {
                System.out.println("❌ Invalid choice!");
                continue;
            }

            switch (choice) {
                case "1" -> showDashboard();
                case "2" -> logout();
            }
        }
    }

    /**
     * Dashboard routing
     */
    private void showDashboard() {
        if (authService.isAdmin()) {
            new AdminDashboard(authService).show();
        } else if (authService.isManager()) {
            new ManagerDashboard(authService).show();
        } else {
            new EmployeeDashboard(authService).show();
        }
    }

    /**
     * Logout
     */
    private void logout() {
        System.out.println("\nLogging out...");
        authService.logout();
        System.out.println("✅ Logged out successfully!");
    }

    private void displayWelcomeMessage() {
        System.out.println("\n======================================");
        System.out.println("   REVWORKFORCE HRM SYSTEM");
        System.out.println("======================================");
        System.out.println("Default Login:");
        System.out.println("Employee ID : ADM001");
        System.out.println("Password    : 1234");
        System.out.println("======================================");
    }
}
