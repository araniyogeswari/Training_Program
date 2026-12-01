
package com.example.welcomeapi;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
public class EmployeeManagementController {

    List<Employee> employees = new ArrayList<>();

    public EmployeeManagementController() {
        employees.add(new Employee(101, "Arun", "IT", 45000));
        employees.add(new Employee(102, "Priya", "HR", 35000));
        employees.add(new Employee(103, "Kumar", "Finance", 50000));
    }

    @GetMapping("/employees")
    public List<Employee> getAllEmployees() {
        return employees;
    }

    @GetMapping("/employees/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == id) {
                return employee;
            }
        }
        return null;
    }

    @PostMapping("/employees")
    public String addEmployee(@RequestBody Employee employee) {
        employees.add(employee);
        return "Employee added successfully";
    }

    @PutMapping("/employees/{id}")
    public String updateSalary(
            @PathVariable int id,
            @RequestBody Employee updatedEmployee) {

        for (Employee employee : employees) {
            if (employee.getEmployeeId() == id) {
                employee.setSalary(updatedEmployee.getSalary());
                return "Employee salary updated successfully";
            }
        }

        return "Employee not found";
    }

    @DeleteMapping("/employees/{id}")
    public String deleteEmployee(@PathVariable int id) {
        for (Employee employee : employees) {
            if (employee.getEmployeeId() == id) {
                employees.remove(employee);
                return "Employee deleted successfully";
            }
        }

        return "Employee not found";
    }
}
