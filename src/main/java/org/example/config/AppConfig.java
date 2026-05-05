package org.example.config;

import org.example.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class AppConfig {

    @Bean
    public List<Employee> employeeList(){
        List<Employee> employeeList = new ArrayList<>();
        employeeList.add(new Employee("1", "enes", "bahar"));
        employeeList.add(new Employee("2", "Laz", "Ziya"));
        employeeList.add(new Employee("3", "mehmet", "karahanlı"));
        employeeList.add(new Employee("4", "abidin", "çapsız"));

        return employeeList;
    }

}
