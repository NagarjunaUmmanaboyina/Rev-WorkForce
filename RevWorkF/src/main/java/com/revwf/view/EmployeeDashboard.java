package com.revwf.view;

import com.revwf.service.AuthService;
import com.revwf.util.InputValidator;

import java.util.Scanner;

public class EmployeeDashboard {

    private final Scanner scanner = new Scanner(System.in);
    private final AuthService authService;

    public EmployeeDashboard(AuthService authService) {
        this.authService = authService;
    }

    public void show() {
        while (true) {
            displayMenu();

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            if (!InputValidator.isValidMenuChoice(choice, 6)) {
                System.out.println("❌ Invalid choice! Please enter 1-6.");
                continue;
            }

            int option = Integer.parseInt(choice);
            if (handleChoice(option)) {
                break;
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n" + "=".repeat(45));
        System.out.println("EMPLOYEE DASHBOARD");
        System.out.println("Logged User: " + authService.getCurrentUser().getEmployeeId());
        System.out.println("=".repeat(45));
        System.out.println("1. Apply Leave");
        System.out.println("2. View Leave Status");
        System.out.println("3. Attendance Summary");
        System.out.println("4. View Performance");
        System.out.println("5. Update Profile");
        System.out.println("6. Back");
        System.out.println("=".repeat(45));
    }

    private boolean handleChoice(int option) {
        switch (option) {
            case 1 -> applyLeave();
            case 2 -> viewLeaveStatus();
            case 3 -> viewAttendance();
            case 4 -> viewPerformance();
            case 5 -> updateProfile();
            case 6 -> {
                return true;
            }
            default -> System.out.println("❌ Invalid option!");
        }
        return false;
    }

    private void applyLeave() {
        System.out.println("\n APPLY LEAVE - Feature will connect DB");
        waitForEnter();
    }

    private void viewLeaveStatus() {
        System.out.println("\n VIEW LEAVE STATUS");
        waitForEnter();
    }

    private void viewAttendance() {
        System.out.println("\n ATTENDANCE SUMMARY");
        waitForEnter();
    }

    private void viewPerformance() {
        System.out.println("\n VIEW PERFORMANCE");
        waitForEnter();
    }

    private void updateProfile() {
        System.out.println("\n UPDATE PROFILE");
        waitForEnter();
    }

    private void waitForEnter() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
