package com.snehal.devsecops;

public class App {

    public static void main(String[] args) {

        EmployeeService employeeService = new EmployeeService();

        Employee employee = new Employee(
                101,
                "Snehal",
                "snehal@example.com",
                "DevOps"
        );

        employeeService.addEmployee(employee);

        System.out.println("Employee Management Service Started");

        employeeService.getAllEmployees().forEach(
                item -> System.out.println(
                        item.getId() + " | " +
                        item.getName() + " | " +
                        item.getEmail() + " | " +
                        item.getDepartment()
                )
        );
    }
}
