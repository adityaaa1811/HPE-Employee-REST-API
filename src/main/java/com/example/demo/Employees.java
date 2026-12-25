package com.example.demo;

import java.util.List;

public class Employees {

    private final List<Employee> employees = List.of(
        new Employee("Alex", "Smith", "101",
                     "alex@example.com", "Software Engineer"),
        new Employee("Sam", "Wilson", "102",
                     "sam@example.com", "Developer"),
        new Employee("Taylor", "Brown", "103",
                     "taylor@example.com", "Manager")
    );

    public List<Employee> getEmployees() {
        return employees;
    }
}
