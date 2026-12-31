package com.snehal.devsecops;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        employeeService = new EmployeeService();
    }

    @Test
    void shouldAddEmployeeSuccessfully() {

        Employee employee = new Employee(
                101, "Snehal", "snehal@example.com", "DevOps");

        Employee result = employeeService.addEmployee(employee);

        assertEquals(101, result.getId());
        assertEquals("Snehal", result.getName());
    }

    @Test
    void shouldRejectNullEmployee() {

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.addEmployee(null)
        );
    }

    @Test
    void shouldRejectInvalidEmployeeName() {

        Employee employee = new Employee(
                102, "", "test@example.com", "DevOps");

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.addEmployee(employee)
        );
    }

    @Test
    void shouldRejectInvalidEmail() {

        Employee employee = new Employee(
                103, "Snehal", "invalid-email", "DevOps");

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.addEmployee(employee)
        );
    }

    @Test
    void shouldRejectMissingDepartment() {

        Employee employee = new Employee(
                104, "Snehal", "test@example.com", "");

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.addEmployee(employee)
        );
    }

    @Test
    void shouldRejectDuplicateEmployeeId() {

        Employee employee1 = new Employee(
                105, "Snehal", "snehal@example.com", "DevOps");

        Employee employee2 = new Employee(
                105, "Rahul", "rahul@example.com", "Testing");

        employeeService.addEmployee(employee1);

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.addEmployee(employee2)
        );
    }

    @Test
    void shouldFindEmployeeById() {

        Employee employee = new Employee(
                106, "Snehal", "snehal@example.com", "DevOps");

        employeeService.addEmployee(employee);

        Optional<Employee> result =
                employeeService.findEmployeeById(106);

        assertTrue(result.isPresent());
        assertEquals("Snehal", result.get().getName());
    }

    @Test
    void shouldReturnEmptyWhenEmployeeDoesNotExist() {

        assertTrue(employeeService.findEmployeeById(999).isEmpty());
    }

    @Test
    void shouldReturnAllEmployees() {

        employeeService.addEmployee(
                new Employee(107, "Snehal", "snehal@example.com", "DevOps"));

        employeeService.addEmployee(
                new Employee(108, "Rahul", "rahul@example.com", "Testing"));

        List<Employee> employees = employeeService.getAllEmployees();

        assertEquals(2, employees.size());
    }

    @Test
    void shouldDeleteEmployeeSuccessfully() {

        employeeService.addEmployee(
                new Employee(109, "Snehal", "snehal@example.com", "DevOps"));

        assertTrue(employeeService.deleteEmployee(109));
        assertTrue(employeeService.findEmployeeById(109).isEmpty());
    }

    @Test
    void shouldReturnFalseWhenDeletingNonExistingEmployee() {

        assertFalse(employeeService.deleteEmployee(999));
    }

    @Test
    void shouldUpdateEmployeeSuccessfully() {

        employeeService.addEmployee(
                new Employee(110, "Snehal", "old@example.com", "DevOps"));

        Employee updated = employeeService.updateEmployee(
                110, "Snehal Shinde", "new@example.com", "SRE");

        assertEquals("Snehal Shinde", updated.getName());
        assertEquals("new@example.com", updated.getEmail());
        assertEquals("SRE", updated.getDepartment());
    }

    @Test
    void shouldRejectUpdateForNonExistingEmployee() {

        assertThrows(
                IllegalArgumentException.class,
                () -> employeeService.updateEmployee(
                        999, "Snehal", "test@example.com", "DevOps")
        );
    }
}
