package com.gurpreet.employee.self.demo.orchestrator;

import com.gurpreet.employee.self.demo.entity.Employee1;
import com.gurpreet.employee.self.demo.service.EmployeeService;
import com.gurpreet.employee.self.demo.utils.EmployeeValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EmployeeOrchestrator {

 private final EmployeeService employeeService;

    public Employee1 getEmployee(Integer empId) {
        EmployeeValidator.checkMandatoryFields(empId);
        return employeeService.getEmployee(empId);
    }

    public boolean addEmployee(Employee1 employee) {
        return employeeService.addEmployee(employee);
    }
}
