package com.naren.java.demo.controller;

import com.naren.java.demo.model.Employee;
import com.naren.java.demo.service.EmployeeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Tag(name = "This is all about my employee controller APIs", description = "APIs for managing employees- get, add, update and delete employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @PostMapping("/addEmp")
    public Employee ceateEmployee(@RequestBody Employee employee) {
        return employeeService.ceateEmployee(employee);
    }

    @Operation(summary = "Get employee by id API",description = "This API is used to get employee by id")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Employee found"),
            @ApiResponse(responseCode = "400", description = "Invalid ID supplied"),
            @ApiResponse(responseCode = "404", description = "Employee not found"),
            @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping("/emp/{id}")
    public Employee getEmployee(@PathVariable("id") int id) {
        return employeeService.getEmployee(id);

    }

    @GetMapping("/allEmp")
    public List<Employee> getAllEmployee() {
        return employeeService.getAllEmployee();

    }


    @PutMapping("update/{empId}")
    public Employee updateEmployee(@RequestBody Employee employee, @PathVariable int empId) {
        return employeeService.updateEmployee(employee, empId);

    }

    //delete employee
    @DeleteMapping("/delete/{empId}")
    public String deleteEmployee(@PathVariable int empId) {
        employeeService.deleteEmployee(empId);
        return "Employee deleted successfully";
    }
}
