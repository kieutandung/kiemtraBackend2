package com.kiemtra.backend2.service.employee;

import com.kiemtra.backend2.model.Employee;
import com.kiemtra.backend2.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
@Service
public class EmployeeService implements IEmployeeService{
    @Autowired
    private EmployeeRepository employeeRepository;
    public Iterable<Employee> findAll() {
        return employeeRepository.findAll();
    }
    @Override
    public List<Employee> findAllSortedByAge() {
        return employeeRepository.findAllByOrderByAgeAsc();
    }
    @Override
    public Optional<Employee> findById(Long id) {
        return employeeRepository.findById(id);
    }
    @Override
    public void save(Employee employee) {
        employeeRepository.save(employee);
    }
    @Override
    public void remote(Long id) {
        employeeRepository.deleteById(id);
    }
}
