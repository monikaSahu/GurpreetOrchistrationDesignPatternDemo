package com.gurpreet.employee.self.demo.service;

import com.gurpreet.employee.self.demo.dao.EmployeeDao;

import com.gurpreet.employee.self.demo.entity.Employee1;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeDao employeeDao;

    public Employee1 getEmployee(Integer empId) {
        return employeeDao.getEmployee(empId);
    }

    public boolean addEmployee(Employee1 employee){
        return employeeDao.addEmployee(employee);
    }

}
