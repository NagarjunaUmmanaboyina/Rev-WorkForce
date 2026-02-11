package com.revwf.service;

import com.revwf.dao.EmployeeDAO;
import com.revwf.dao.UserDAO;
import com.revwf.model.*;

import java.util.List;

public class EmployeeService {

    private final EmployeeDAO employeeDAO = new EmployeeDAO();
    private final UserDAO userDAO = new UserDAO();

    public boolean createEmployeeWithUser(String employeeCode, String email, String password,
                                          UserRole role, Employee employee) {

        User user = new User();
        user.setEmployeeId(employeeCode);
        user.setEmail(email);
        user.setPasswordHash(password);
        user.setRole(role);
        user.setActive(true);

        boolean userCreated = userDAO.createUser(user);
        if (!userCreated) return false;

        User createdUser = userDAO.getUserByEmployeeCode(employeeCode);
        if (createdUser == null) return false;

        employee.setUserId(createdUser.getUserId());
        return employeeDAO.createEmployee(employee);
    }

    public boolean deactivateEmployee(int empId) {
        Employee employee = employeeDAO.getEmployeeById(empId);
        return employee != null && userDAO.deactivateUser(employee.getUserId());
    }

    public boolean reactivateEmployee(int empId) {
        Employee employee = employeeDAO.getEmployeeById(empId);
        return employee != null && userDAO.reactivateUser(employee.getUserId());
    }

    public Employee getEmployeeByEmployeeId(String employeeCode) {
        return employeeDAO.getEmployeeByEmployeeId(employeeCode);
    }

    public List<Employee> getAllEmployees() {
        return employeeDAO.getAllEmployees();
    }
}
