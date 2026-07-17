package com.springbootEmployee.EmployeeDB.service;

import com.springbootEmployee.EmployeeDB.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;


public interface EmployeeService {

    List<Employee> findAll();
    Employee findById(int id);
    Employee save(Employee theEmployee);
    void deleteById(int empId);
    Employee saveNewEmp(Employee emplyee);

}
