package com.example.employee.service;

import com.example.employee.entity.Employee;
import com.example.employee.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee saveEmployee(Employee employee){
        return employeeRepository.save(employee);
    }

    public Employee findByIdEmployee(int id){
        Optional<Employee> optional = employeeRepository.findById(id);
       if (optional.isPresent()){
           Employee employee=optional.get();
           return employee;
       }
       else {
           return null;
       }
    }

    public String deleteEmployee(int id){
       employeeRepository.deleteById(id);
       return "Employee Deleted : "+ id;
    }

    public List<Employee> findAll(){
        return employeeRepository.findAll();
    }

    public Employee updateEmployee(int id ,String employeeName){
        Optional<Employee> employee = employeeRepository.findById(id);
       if (employee.isPresent()){
           Employee employee1=employee.get();
           employee1.setEmployeeName(employeeName);
           return employeeRepository.save(employee1);
       }
       return null;
    }
}

