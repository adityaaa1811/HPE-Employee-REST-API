package com.example.demo;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeController {

    private final Employees employees =
        EmployeeManager.initializeEmployees();

    @GetMapping("/employees")
    public List<Employee> getEmployees() {
        return employees.getEmployees();
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee employee) {
        employees.addEmployee(employee);
        return employee;
    }
}