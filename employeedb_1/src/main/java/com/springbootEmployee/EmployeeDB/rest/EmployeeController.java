package com.springbootEmployee.EmployeeDB.rest;
import com.springbootEmployee.EmployeeDB.entity.Employee;
import com.springbootEmployee.EmployeeDB.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
//@CrossOrigin("http://localhost:3000")
public class EmployeeController {

    EmployeeService employeeService;

    private RestTemplate template;

    @Autowired
    public EmployeeController(EmployeeService theEmployeeService){
        this.employeeService = theEmployeeService;
    }

    @GetMapping("/employees")
    public List<Employee> findAllEmpl() throws Exception {



//        MediaType contentType = entity.getHeaders().getContentType();
        return employeeService.findAll();

    }

    @GetMapping("/employees/{employeeId}")
    public Employee findById(@PathVariable int employeeId){
        Employee emp = employeeService.findById(employeeId);

        if(emp == null){
            throw new RuntimeException("Employee is not found: " + emp);
        }
        return emp;
    }

    @PostMapping("/employees")
    public Employee createEmpl(@RequestBody Employee theEmployee) {
        return this.employeeService.save(theEmployee);
    }

    @PostMapping("/employees/ss")
    public Employee createEmployee(@RequestBody Employee emplyee) {

        return employeeService.saveNewEmp(emplyee);
    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee theEmployee){

        Employee emplyee = employeeService.save(theEmployee);
        return emplyee;
    }

    @DeleteMapping("/employees/{employeeId}")
    public String deleteById(@PathVariable int employeeId){

        Employee emply = employeeService.findById(employeeId);
        if(emply == null){
            throw new RuntimeException("Employee Id is not found" + employeeId);
        }
        employeeService.deleteById(employeeId);

        return "Employee deleted By Id: "+ emply;

    }


}
