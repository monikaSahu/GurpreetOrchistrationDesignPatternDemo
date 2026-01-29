package com.gurpreet.employee.self.demo.dao;

import com.gurpreet.employee.self.demo.entity.Employee1;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployeeDao {

    private List<Employee1> employeeList = new ArrayList<>();

    public EmployeeDao() {
        employeeList = new ArrayList<>(mockData());
    }

    public List<Employee1> mockData() {
        Employee1 e1 = Employee1.builder().empId(1).name("Monu").age(25).build();
        Employee1 e2 = Employee1.builder().empId(2).name("Sonu").age(25).build();
        Employee1 e3 = Employee1.builder().empId(3).name("Tonu").age(25).build();
        return List.of(e1, e2, e3);
    }

    public boolean addEmployee(Employee1 employee) {
        return employeeList.add(employee);
    }

    public Employee1 getEmployee(Integer empId) {
        return employeeList.stream().filter(value -> value.getEmpId() == empId).toList().getFirst();
    }
}
