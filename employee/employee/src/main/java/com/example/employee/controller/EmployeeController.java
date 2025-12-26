package com.example.employee.controller;

import com.example.employee.EmployeeApplication;
import com.example.employee.entity.Employee;
import com.example.employee.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
@CrossOrigin(origins = "http://localhost:63342")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/save")
    public Employee saveEmployee( @RequestBody Employee employee){
       return employeeService.saveEmployee(employee);
    }
    @GetMapping("/findById/{employeeId}")
    public Employee findByIdEmployee(@PathVariable int employeeId){
        return employeeService.findByIdEmployee(employeeId);
    }

    @DeleteMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable int id){
        employeeService.deleteEmployee(id);
        return "Employee Deleted";
    }

    @GetMapping("/get")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }

    @PutMapping("/update/{id}/{employeename}")
    public String updateEmployee(int id,String employeeName){
        employeeService.updateEmployee(id,employeeName);
        return "Employee Updated ";
    }
}
