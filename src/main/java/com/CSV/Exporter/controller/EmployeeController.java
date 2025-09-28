package com.CSV.Exporter.controller;

import com.CSV.Exporter.Service.EmployeeService;
import com.CSV.Exporter.Entity.EmployeeDTO;
import com.CSV.Exporter.Entity.Employee;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import java.util.List;

@RequestMapping("/api")
@RestController
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/csv")
    public ResponseEntity<byte[]> getEmployeeCSV() {
        return employeeService.getEmployeeCSVResponse();
    }

    @PostMapping("/employees")
    public ResponseEntity<Employee> addEmployee(@RequestBody EmployeeDTO employeeDTO) {
        return employeeService.saveEmployeeResponse(employeeDTO);
    }

    @PostMapping("/employees/batch")
    public ResponseEntity<List<Employee>> addEmployees(@RequestBody List<EmployeeDTO> employeeDTOs) {
        return employeeService.saveEmployeesResponse(employeeDTOs);
    }

    @GetMapping("/employees")
    public ResponseEntity<List<Employee>> getAllEmployees() {
        return employeeService.getAllEmployeesResponse();
    }
}