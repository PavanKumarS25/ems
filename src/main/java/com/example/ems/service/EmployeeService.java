package com.example.ems.service;

import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public Employee createEmployee(Employee e) {
        return employeeRepository.save(e);
    }

    public Employee updateEmployee(Long id, Employee e) {
        Employee exist = employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found"));
        exist.setAge(e.getAge());
        exist.setId(id);
        exist.setDepartment(e.getDepartment());
        exist.setName(e.getName());
        exist.setEmail(e.getEmail());
        return employeeRepository.save(exist);
    }

    public Employee get(Long id){
        return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found with given id "+id));
    }

    public List<Employee> list(){
        return employeeRepository.findAll();
    }

    public void  delete(Long id){
        employeeRepository.deleteById(id);
    }
}
