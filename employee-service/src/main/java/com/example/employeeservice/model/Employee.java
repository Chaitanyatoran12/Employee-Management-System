
package com.example.employeeservice.model;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;

/**
 * Employee POJO used for requests/responses (data persisted via JDBC).
 */
public class Employee {
    private Long id;
    @NotBlank
    private String name;
    private String department;
    private String position;
    @Min(0)
    private Double salary;

    public Employee() {}
    public Employee(Long id, String name, String department, String position, Double salary) {
        this.id = id; this.name = name; this.department = department; this.position = position; this.salary = salary;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public Double getSalary() { return salary; }
    public void setSalary(Double salary) { this.salary = salary; }
}
