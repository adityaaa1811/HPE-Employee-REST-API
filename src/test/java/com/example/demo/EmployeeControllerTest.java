package com.example.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeControllerTest {

    private EmployeeController controller;

    @BeforeEach
    void setUp() {
        controller = new EmployeeController();
    }

    @Test
    void testInitialEmployeeCount() {
        assertEquals(3, controller.getEmployees().size());
    }

    @Test
    void testGetEmployeeDetails() {
        Employee employee = controller.getEmployees().get(0);

        assertEquals("Alex", employee.getFirst_name());
        assertEquals("Smith", employee.getLast_name());
        assertEquals("101", employee.getEmployee_id());
        assertEquals("alex@example.com", employee.getEmail());
        assertEquals("Software Engineer", employee.getTitle());
    }

    @Test
    void testAddEmployee() {
        Employee employee = new Employee(
            "John", "Doe", "104",
            "john@example.com", "Engineer"
        );

        Employee result = controller.addEmployee(employee);

        assertNotNull(result);
        assertEquals("104", result.getEmployee_id());
        assertEquals(4, controller.getEmployees().size());
    }

    @Test
    void testExistingEmployeesAfterAdding() {
        Employee employee = new Employee(
            "John", "Doe", "104",
            "john@example.com", "Engineer"
        );

        controller.addEmployee(employee);

        List<Employee> employees = controller.getEmployees();

        assertEquals(4, employees.size());
        assertEquals("Alex", employees.get(0).getFirst_name());
        assertEquals("John", employees.get(3).getFirst_name());
    }
}
