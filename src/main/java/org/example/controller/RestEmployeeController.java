package org.example.controller;

import org.example.model.Employee;
import org.example.model.UpdateEmployeeRequest;
import org.example.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/employee") // hepsinin ortak kökü
public class RestEmployeeController {

    @Autowired // contextte oluşan beani aldık
    private EmployeeService employeeService;


    @GetMapping(path = "/list")   //http://localhost:8080/rest/api/employee/list
    //Tarayıcıdan .../employee-list adresine bir istek geldiğinde bu metodun çalışmasını sağlar.
    public List<Employee> getAllEmployeeList(){


        return employeeService.getAllEmployeeList();
    }

    @GetMapping(path = "/list/{id}")
    public Employee getEmployeeById(@PathVariable(name = "id", required = true) String id){

        return employeeService.getEmployeeById(id);

    }

    @GetMapping(path = "with-params")
    public List<Employee> getEmployeeWithParams(@RequestParam(name = "firstName", required = false) String firstName,
                                                @RequestParam(name = "lastName", required = false) String lastName){


        return employeeService.getEmployeeWithParams(firstName, lastName);
    }


    @PostMapping(path = "/save-employee")
    public Employee saveEmployee(@RequestBody Employee newEmployee){

        return employeeService.saveEmployee(newEmployee);
    }

    @DeleteMapping(path = "/delete-employee/{id}")
    public boolean deleteEmployee(@PathVariable(name = "id") String id){

        return employeeService.deleteEmployee(id);
    }

    @PutMapping(path = "/update-employee/{id}")
    public Employee updateEmployee(@PathVariable(name = "id") String id, @RequestBody UpdateEmployeeRequest request){

        return employeeService.updateEmployee(id, request);
    }



}
