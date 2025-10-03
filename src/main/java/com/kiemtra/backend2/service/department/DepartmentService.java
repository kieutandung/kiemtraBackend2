package com.kiemtra.backend2.service.department;

import com.kiemtra.backend2.model.Department;
import com.kiemtra.backend2.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
@Service
public class DepartmentService implements IDepartmentService{
    @Autowired
    private DepartmentRepository departmentRepository;
    @Override
    public Iterable<Department> findAll() {
        return departmentRepository.findAll();
    }
    @Override
    public Optional<Department> findById(Long id) {
        return departmentRepository.findById(id);
    }
    @Override
    public void save(Department department) {
        departmentRepository.save(department);
    }
    @Override
    public void remote(Long id) {
        departmentRepository.deleteById(id);
    }
}
