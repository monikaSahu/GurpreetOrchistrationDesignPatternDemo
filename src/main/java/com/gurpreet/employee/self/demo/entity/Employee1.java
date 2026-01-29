package com.gurpreet.employee.self.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Entity
public class Employee1 {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    int empId;
    String name;
    int age;
}
