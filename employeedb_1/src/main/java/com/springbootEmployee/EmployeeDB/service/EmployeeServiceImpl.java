package com.springbootEmployee.EmployeeDB.service;

import com.springbootEmployee.EmployeeDB.entity.Employee;
import com.springbootEmployee.EmployeeDB.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    EmployeeRepository employeeRepository;

    private RestTemplate restTemplate;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository theemployeeRepository, RestTemplate theRestTemplate){

        employeeRepository = theemployeeRepository;
        restTemplate = theRestTemplate;
    }

    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(int employeeId) {
        Optional<Employee> result = employeeRepository.findById(employeeId);

        Employee emplyee = null;
        if(result.isPresent()){
            emplyee = result.get();
        }else{
            throw new RuntimeException("Desired Id is not Found"+employeeId);
        }
        return emplyee;

    }

    @Override
    public Employee save(Employee theEmployee) {
        return employeeRepository.save(theEmployee);
    }

    @Override
    public void deleteById(int theId) {
        employeeRepository.deleteById(theId);
    }

    @Override
    public Employee saveNewEmp(Employee emplyee) {
        HttpHeaders headers = new HttpHeaders();
//
//        String basicAuth = SecureCrypto.encode("my-secret-key", );
        headers.setBasicAuth("susan", "james123");
        headers.add("Content-Type", "application/json");
//        headers.add("Content-Type", "application/json");

//        Employee empl = new Employee("rajeev","james123", "james@email.com");

//        HttpEntity<Map<String, Object>> httpEntity = new HttpEntity(headers);

        ResponseEntity<Employee> entity = restTemplate.exchange("http://localhost:8090/api/employees",
                HttpMethod.POST,
                new HttpEntity<>(emplyee, headers),
                Employee.class);
//        Employee empl = employeeService.save(theEmployee);
        System.out.println(entity.getBody().toString());
        return entity.getBody();
    }


}
