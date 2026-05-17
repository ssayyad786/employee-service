package com.example.employeeservice.controller;

import com.example.employeeservice.model.Employee;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@RestController
public class EmployeeController {

    @Value("${app.environment:local}")
    private String environment;

    @GetMapping("/hello")
    public Map<String, String> hello() {
        return Map.of(
                "message", "Hello from employee-service",
                "environment", environment
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
                "status", "UP",
                "time", Instant.now().toString()
        );
    }

    @GetMapping("/employees")
    public List<Employee> employees() {
        return List.of(
                new Employee(1, "Suhail", "Java Developer"),
                new Employee(2, "Aisha", "QA Engineer"),
                new Employee(3, "Rahul", "DevOps Engineer")
        );
    }
}
