
package com.example.employeeservice.service;

import com.example.employeeservice.model.Employee;
import com.example.employeeservice.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Employee service containing business logic and examples of Java 8 Streams.
 */
@Service
public class EmployeeService {
    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) { this.repo = repo; }

    public Employee create(Employee e) {
        repo.save(e);
        List<Employee> all = repo.findAll();
        return all.get(all.size() - 1);
    }

    public List<Employee> list() {
        return repo.findAll();
    }

    public Optional<Employee> get(Long id) {
        return repo.findById(id);
    }

    public Employee update(Long id, Employee e) {
        repo.update(id, e);
        return repo.findById(id).orElse(null);
    }

    public void delete(Long id) {
        repo.delete(id);
    }

    public Map<String, Long> countByDepartment() {
        return repo.findAll().stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));
    }

    public List<Employee> highEarners(double threshold) {
        return repo.findAll().stream()
                .filter(emp -> emp.getSalary() != null && emp.getSalary() > threshold)
                .collect(Collectors.toList());
    }
}
