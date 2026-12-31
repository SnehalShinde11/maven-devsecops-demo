package com.snehal.devsecops;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();

    public Employee addEmployee(Employee employee) {

        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        if (employee.getName() == null || employee.getName().isBlank()) {
            throw new IllegalArgumentException("Employee name is required");
        }

        if (employee.getEmail() == null || !employee.getEmail().contains("@")) {
            throw new IllegalArgumentException("Valid email is required");
        }

        if (employee.getDepartment() == null || employee.getDepartment().isBlank()) {
            throw new IllegalArgumentException("Department is required");
        }

        if (findEmployeeById(employee.getId()).isPresent()) {
            throw new IllegalArgumentException("Employee ID already exists");
        }

        employees.add(employee);
        return employee;
    }

    public Optional<Employee> findEmployeeById(int id) {
        return employees.stream()
                .filter(employee -> employee.getId() == id)
                .findFirst();
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public boolean deleteEmployee(int id) {
        return employees.removeIf(employee -> employee.getId() == id);
    }

    public Employee updateEmployee(
            int id, String name, String email, String department) {

        Employee employee = findEmployeeById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Employee not found"));

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name is required");
        }

        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Valid email is required");
        }

        if (department == null || department.isBlank()) {
            throw new IllegalArgumentException("Department is required");
        }

        employee.updateDetails(name, email, department);
        return employee;
    }
}
