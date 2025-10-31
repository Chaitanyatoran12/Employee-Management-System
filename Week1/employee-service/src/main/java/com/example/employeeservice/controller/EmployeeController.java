
package com.example.employeeservice.controller;

import com.example.employeeservice.model.Employee;
import com.example.employeeservice.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * EmployeeController exposes CRUD endpoints secured by JWT.
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) { this.service = service; }

    @Operation(summary = "List all employees")
    @GetMapping
    public ResponseEntity<List<Employee>> list() {
        return ResponseEntity.ok(service.list());
    }

    @Operation(summary ="Get employee by id")
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable Long id) {
        return service.get(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary ="Create a new employee")
    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Employee e, HttpServletRequest req) {
        Employee saved = service.create(e);
        return ResponseEntity.ok(saved);
    }

    @Operation(summary ="Update an employee")
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Employee e) {
        Employee updated = service.update(id, e);
        return ResponseEntity.ok(updated);
    }

    @Operation(summary ="Delete an employee")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok(Map.of("deleted", true));
    }

    @Operation(summary ="Count employees by department (stream example)")
    @GetMapping("/stats/by-department")
    public ResponseEntity<?> byDept() {
        return ResponseEntity.ok(service.countByDepartment());
    }

    @Operation(summary ="High earners filter (stream example)")
    @GetMapping("/stats/high-earners")
    public ResponseEntity<?> highEarners(@RequestParam double threshold) {
        return ResponseEntity.ok(service.highEarners(threshold));
    }
}
