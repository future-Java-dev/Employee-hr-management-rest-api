package com.example.Employee_hr_management_rest_api.controller;
import com.example.Employee_hr_management_rest_api.model.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class Employeecontroller {
	 // In-memory storage
    private Map<Integer, Employee> employeeMap = new HashMap<>();

    // ✅ CREATE - POST
    @PostMapping
    public String addEmployee(@RequestBody Employee employee) {
        employeeMap.put(employee.getId(), employee);
        return "Employee added";
    }

    // ✅ READ - GET by ID
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable int id) {
        return employeeMap.get(id);
    }

    // ✅ READ - GET all
    @GetMapping
    public Collection<Employee> getAllEmployees() {
        return employeeMap.values();
    }

    // ✅ UPDATE - PUT
    @PutMapping("/{id}")
    public String updateEmployee(@PathVariable int id,
                                 @RequestBody Employee employee) {
        employeeMap.put(id, employee);
        return "Employee updated";
    }

    // ✅ DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {
        employeeMap.remove(id);
        return "Employee deleted";
    }
}
