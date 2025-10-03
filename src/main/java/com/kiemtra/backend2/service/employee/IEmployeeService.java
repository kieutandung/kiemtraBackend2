package com.kiemtra.backend2.service.employee;

import com.kiemtra.backend2.model.Employee;
import com.kiemtra.backend2.service.IGeneralService;

import java.util.List;

public interface IEmployeeService extends IGeneralService<Employee> {
    List<Employee> findAllSortedByAge();
}
