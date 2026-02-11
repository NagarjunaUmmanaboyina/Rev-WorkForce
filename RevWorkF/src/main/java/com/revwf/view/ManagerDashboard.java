package com.revwf.view;

import com.revwf.service.AuthService;
import java.util.Scanner;

public class ManagerDashboard {

    private final Scanner scanner;
    private final AuthService authService;

    public ManagerDashboard(AuthService authService) {
        this.scanner = new Scanner(System.in);
        this.authService = authService;
    }

    public void show() {
        while (true) {
            displayMenu();

            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            if (!choice.matches("\\d+") || Integer.parseInt(choice) < 1 || Integer.parseInt(choice) > 7) {
                System.out.println("❌ Invalid choice! Please enter a number between 1-7.");
                continue;
            }

            int option = Integer.parseInt(choice);
            if (handleMenuChoice(option)) {
                break;
            }
        }
    }

    private void displayMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("MANAGER DASHBOARD");
        System.out.println("User: " + authService.getCurrentUser().getEmployeeId());
        System.out.println("=".repeat(50));
        System.out.println("1. Approve / Reject Leave Requests");
        System.out.println("2. Review Performance Documents");
        System.out.println("3. Team Leave Management");
        System.out.println("4. Team Performance Management");
        System.out.println("5. Team Attendance Summary");
        System.out.println("6. Employee Features");
        System.out.println("7. Back to Main Menu");
        System.out.println("=".repeat(50));
    }

    private boolean handleMenuChoice(int choice) {
        switch (choice) {
            case 1 -> approveRejectLeaveRequests();
            case 2 -> reviewPerformanceDocuments();
            case 3 -> showTeamLeaveManagement();
            case 4 -> showTeamPerformanceManagement();
            case 5 -> viewTeamAttendance();
            case 6 -> new EmployeeDashboard(authService).show();
            case 7 -> { return true; }
            default -> System.out.println("Invalid choice!");
        }
        return false;
    }

    private void approveRejectLeaveRequests() {
        System.out.println("\n APPROVE / REJECT LEAVE REQUESTS");
        waitForEnter();
    }

    private void reviewPerformanceDocuments() {
        System.out.println("\n REVIEW PERFORMANCE DOCUMENTS");
        waitForEnter();
    }

    private void showTeamLeaveManagement() {
        System.out.println("\n TEAM LEAVE MANAGEMENT");
        waitForEnter();
    }

    private void showTeamPerformanceManagement() {
        System.out.println("\n TEAM PERFORMANCE MANAGEMENT");
        waitForEnter();
    }

    private void viewTeamAttendance() {
        System.out.println("\n TEAM ATTENDANCE SUMMARY");
        waitForEnter();
    }

    private void waitForEnter() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
