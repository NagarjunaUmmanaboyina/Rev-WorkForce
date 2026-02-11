package com.revwf.view;

import com.revwf.service.AuthService;
import com.revwf.service.EmployeeService;
import com.revwf.service.LeaveService;
import com.revwf.util.InputValidator;

import java.util.Scanner;

public class AdminDashboard {

    private final Scanner scanner;
    private final AuthService authService;
    private final EmployeeService employeeService;
    private final LeaveService leaveService;

    public AdminDashboard(AuthService authService) {
        this.scanner = new Scanner(System.in);
        this.authService = authService;
        this.employeeService = new EmployeeService();
        this.leaveService = new LeaveService();
    }

    // ================== MAIN DASHBOARD ==================

    public void show() {
        while (true) {
            displayMenu();

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            if (!InputValidator.isValidMenuChoice(choice, 7)) {
                System.out.println("❌ Invalid choice! Please enter a number between 1-7.");
                continue;
            }

            int option = Integer.parseInt(choice);
            if (handleMenuChoice(option)) {
                break; // Back to main menu
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("ADMIN DASHBOARD");
        System.out.println("User: " + authService.getCurrentUser().getEmployeeId());
        System.out.println("=".repeat(50));
        System.out.println("1. Employee Management");
        System.out.println("2. Department Management");
        System.out.println("3. Designation Management");
        System.out.println("4. Leave Management");
        System.out.println("5. System Configuration");
        System.out.println("6. Holiday Management");
        System.out.println("7. Back to Main Menu");
        System.out.println("=".repeat(50));
    }

    private boolean handleMenuChoice(int choice) {
        switch (choice) {
            case 1:
                showEmployeeManagement();
                break;
            case 2:
                showDepartmentManagement();
                break;
            case 3:
                showDesignationManagement();
                break;
            case 4:
                showLeaveManagement();
                break;
            case 5:
                showSystemConfiguration();
                break;
            case 6:
                showHolidayManagement();
                break;
            case 7:
                return true; // Back
            default:
                System.out.println("❌ Invalid choice!");
        }
        return false;
    }

    // ================== PLACEHOLDER IMPLEMENTATIONS ==================

    private void showEmployeeManagement() {
        System.out.println("\n👥 Employee Management");
        System.out.println("Employee management features available.");
        waitForEnter();
    }

    private void showDepartmentManagement() {
        System.out.println("\n🏢 Department Management");
        System.out.println("Department management features available.");
        waitForEnter();
    }

    private void showDesignationManagement() {
        System.out.println("\n👔 Designation Management");
        System.out.println("Designation management features available.");
        waitForEnter();
    }

    private void showLeaveManagement() {
        System.out.println("\n📅 Leave Management");
        System.out.println("Leave management features available.");
        waitForEnter();
    }

    private void showSystemConfiguration() {
        System.out.println("\n⚙️ System Configuration");
        System.out.println("System configuration features available.");
        waitForEnter();
    }

    private void showHolidayManagement() {
        System.out.println("\n🎉 Holiday Management");
        System.out.println("Holiday management features available.");
        waitForEnter();
    }

    // ================== UTIL ==================

    private void waitForEnter() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
