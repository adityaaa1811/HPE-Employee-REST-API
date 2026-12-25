package com.example.demo;

import java.util.List;

public class EmployeeManager {

    public static Employees initializeEmployees() {
        Employees employees = new Employees();

        employees.setEmployees(List.of(
            new Employee("Alex", "Smith", "101",
                         "alex@example.com", "Software Engineer"),
            new Employee("Sam", "Wilson", "102",
                         "sam@example.com", "Developer"),
            new Employee("Taylor", "Brown", "103",
                         "taylor@example.com", "Manager")
        ));

        return employees;
    }
}
