package com.cluster.ems.controller;

import com.cluster.ems.dto.EmployeeDto;
import com.cluster.ems.service.EmployeeService;
import com.cluster.ems.service.EmployeeServiceImpl;
import com.cluster.ems.service.EmployeeServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController 
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // 🟢 Create new employee
    @PostMapping
    public EmployeeDto createEmployee(@RequestBody EmployeeDto EmployeeDto) {
        return employeeService.createEmployee(EmployeeDto);
    }

    @GetMapping("/page")
    public ResponseEntity<Page<EmployeeDto>> getEmployeesPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {
        return ResponseEntity.ok(employeeService.getAllEmployees(page, size, sortBy, direction));
    }
//     🟢 Get all employees
   @GetMapping
    public List<EmployeeDto> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // 🟢 Get employee by ID
    @GetMapping("/{id}")
    public EmployeeDto getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    // 🟠 Update employee details
    @PutMapping("/{id}")
    public EmployeeDto updateEmployee(@PathVariable Long id, @RequestBody EmployeeDto EmployeeDto) {
        return employeeService.updateEmployee(id, EmployeeDto);
    }

    // 🔴 Delete employee
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return "Employee deleted successfully with ID: " + id;
    }



}
