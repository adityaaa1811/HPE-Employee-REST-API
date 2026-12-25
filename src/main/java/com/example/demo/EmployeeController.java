package com.example.demo;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {

    private final Employees employees =
        EmployeeManager.initializeEmployees();

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return employees.getEmployees();
    }
}
