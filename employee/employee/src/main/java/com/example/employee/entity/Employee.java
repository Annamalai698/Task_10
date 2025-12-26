package com.example.employee.entity;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "employees")
public class Employee {

    @Id
    private int employeeId;
    private String employeeName;
    private String employeeEmail;
    private String location;


}
