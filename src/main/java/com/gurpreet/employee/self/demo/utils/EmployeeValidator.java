package com.gurpreet.employee.self.demo.utils;

import java.util.Objects;

public class EmployeeValidator {
    public static void checkMandatoryFields(Integer str){
        if(Objects.isNull(str)){
            throw new RuntimeException("Fields is null");
        }
    }
}
