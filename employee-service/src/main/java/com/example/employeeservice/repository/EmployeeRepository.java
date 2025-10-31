
package com.example.employeeservice.repository;

import com.example.employeeservice.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository using JdbcTemplate for CRUD operations.
 */
@Repository
public class EmployeeRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Employee> rowMapper = (rs, rowNum) -> {
        Employee e = new Employee();
        e.setId(rs.getLong("id"));
        e.setName(rs.getString("name"));
        e.setDepartment(rs.getString("department"));
        e.setPosition(rs.getString("position"));
        e.setSalary(rs.getDouble("salary"));
        return e;
    };

    public EmployeeRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public int save(Employee e) {
        return jdbc.update("INSERT INTO employees(name,department,position,salary) VALUES(?,?,?,?)",
                e.getName(), e.getDepartment(), e.getPosition(), e.getSalary());
    }

    public List<Employee> findAll() {
        return jdbc.query("SELECT * FROM employees", rowMapper);
    }

    public Optional<Employee> findById(Long id) {
        try {
            Employee e = jdbc.queryForObject("SELECT * FROM employees WHERE id=?", new Object[]{id}, rowMapper);
            return Optional.of(e);
        } catch (Exception ex) {
            return Optional.empty();
        }
    }

    public int update(Long id, Employee e) {
        return jdbc.update("UPDATE employees SET name=?,department=?,position=?,salary=? WHERE id=?",
                e.getName(), e.getDepartment(), e.getPosition(), e.getSalary(), id);
    }

    public int delete(Long id) {
        return jdbc.update("DELETE FROM employees WHERE id=?", id);
    }
}
