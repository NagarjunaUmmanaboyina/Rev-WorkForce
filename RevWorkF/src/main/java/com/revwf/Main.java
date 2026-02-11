package com.revwf;

import com.revwf.model.UserRole;
import com.revwf.service.AuthService;
import com.revwf.service.EmployeeService;
import com.revwf.model.Employee;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final AuthService authService = new AuthService();
    private static final EmployeeService employeeService = new EmployeeService();

    public static void main(String[] args) {

        System.out.println("=======================================");
        System.out.println("   REVWORKFORCE MANAGEMENT SYSTEM");
        System.out.println("=======================================");

        while (true) {

            System.out.print("\nEmployee Code: ");
            String empCode = scanner.nextLine().trim();

            System.out.print("Password: ");
            String password = scanner.nextLine().trim();

            if (authService.login(empCode, password)) {
                System.out.println("✅ Login Success: " + authService.getCurrentUser().getEmployeeId());
                showMenu();
            } else {
                System.out.println("❌ Login Failed. Try again.");
            }
        }
    }

    private static void showMenu() {

        boolean exit = false;

        while (!exit) {

            System.out.println("\n=========== MAIN MENU ===========");
            System.out.println("1. View Employees");

            if (authService.isAdmin()) {
                System.out.println("2. Register User");
            }

            System.out.println("0. Logout");
            System.out.print("Choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1" -> listEmployees();

                case "2" -> {
                    if (authService.isAdmin()) registerUser();
                    else System.out.println("❌ Unauthorized");
                }

                case "0" -> {
                    authService.logout();
                    exit = true;
                    System.out.println("✅ Logged out");
                }

                default -> System.out.println("❌ Invalid Option");
            }
        }
    }

    private static void listEmployees() {

        List<Employee> employees = employeeService.getAllEmployees();

        if (employees == null || employees.isEmpty()) {
            System.out.println("No Employees Found");
            return;
        }

        System.out.println("\n------ EMPLOYEE LIST ------");

        for (Employee emp : employees) {
            System.out.println(
                    emp.getEmployeeId() + " - " +
                    emp.getFirstName() + " " +
                    emp.getLastName()
            );
        }
    }

    private static void registerUser() {

        System.out.print("Employee Code: ");
        String empCode = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        System.out.print("Role (ADMIN / MANAGER / EMPLOYEE): ");
        String roleText = scanner.nextLine().toUpperCase();

        UserRole role;

        try {
            role = UserRole.valueOf(roleText);
        } catch (Exception e) {
            System.out.println("Invalid role. Defaulting to EMPLOYEE.");
            role = UserRole.EMPLOYEE;
        }

        boolean success = authService.registerUser(empCode, email, password, role);

        System.out.println(success ? "✅ User Created" : "❌ User Creation Failed");
    }
}
