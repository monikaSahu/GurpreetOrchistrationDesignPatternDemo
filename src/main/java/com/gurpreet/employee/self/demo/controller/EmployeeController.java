package com.gurpreet.employee.self.demo.controller;

import com.gurpreet.employee.self.demo.entity.Employee1;
import com.gurpreet.employee.self.demo.orchestrator.EmployeeOrchestrator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1")
@RequiredArgsConstructor
public class EmployeeController {
//    public EmployeeController(EmployeeOrchestrator employeeOrchestrator) {
//        this.employeeOrchestrator = employeeOrchestrator;
//    }

    private final EmployeeOrchestrator employeeOrchestrator;

    @GetMapping("/")
        public ResponseEntity<List<Employee1>> getEmployeeList(@RequestBody String employee){
        List<Employee1> employee1 = null;
        return new ResponseEntity(employee1, HttpStatus.OK);
    }

    @GetMapping("/{empId}")
    public ResponseEntity<Employee1> getEmployee(@PathVariable Integer empId){
        Employee1 employee = employeeOrchestrator.getEmployee(empId);
        return new ResponseEntity(employee, HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<Boolean> addEmployee(@RequestBody Employee1 employee){
        boolean isEmployeeAdded = employeeOrchestrator.addEmployee(employee);
        return new ResponseEntity(isEmployeeAdded, HttpStatus.OK);
    }
}
