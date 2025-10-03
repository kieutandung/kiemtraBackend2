package com.kiemtra.backend2.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Entity
@Table(name = "employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEmployee;
    private String employeeCode;
    private String nameEmployee;
    private String age;
    private String salary;
    @ManyToOne
    @JoinColumn(name = "idDepartment")
    @JsonManagedReference
    private Department department;

    public Employee() {
    }

    public Employee(Long idEmployee, String employeeCode, String nameEmployee, String age, String salary, Department department) {
        this.idEmployee = idEmployee;
        this.employeeCode = employeeCode;
        this.nameEmployee = nameEmployee;
        this.age = age;
        this.salary = salary;
        this.department = department;
    }

    public Long getIdEmployee() {
        return idEmployee;
    }

    public String getEmployeeCode() {
        return employeeCode;
    }

    public void setEmployeeCode(String employeeCode) {
        this.employeeCode = employeeCode;
    }

    public void setIdEmployee(Long idEmployee) {
        this.idEmployee = idEmployee;
    }

    public String getNameEmployee() {
        return nameEmployee;
    }

    public void setNameEmployee(String nameEmployee) {
        this.nameEmployee = nameEmployee;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }
}
