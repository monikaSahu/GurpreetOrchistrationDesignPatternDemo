package com.gurpreet.employee.self.demo.dao.repository;

import com.gurpreet.employee.self.demo.entity.Employee1;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee1,Integer> {
}
