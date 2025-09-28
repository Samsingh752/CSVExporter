package com.CSV.Exporter.Service;

import com.CSV.Exporter.Entity.Employee;
import com.CSV.Exporter.Entity.EmployeeDTO;
import com.CSV.Exporter.Repository.EmployeeRepository;
import com.CSV.Exporter.Util.CSVExporter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    // CSV Export with all logic
    public ResponseEntity<byte[]> getEmployeeCSVResponse() {
        List<Employee> employees = employeeRepository.findAll();

        // Define columns
        Map<String, Function<Employee, Object>> columns = new LinkedHashMap<>();
        columns.put("ID", Employee::getId);
        columns.put("First Name", Employee::getFirstName);
        columns.put("Last Name", Employee::getLastName);
        columns.put("Email", Employee::getEmail);
        columns.put("Salary", Employee::getSalary);

        // Generate CSV
        byte[] csvBytes = CSVExporter.convertToCSV(employees, columns);

        // Create headers with timestamp filename
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        String filename = "employees_" + timestamp + ".csv";

        HttpHeaders headers = new HttpHeaders();
        headers.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + filename);
        headers.setContentType(MediaType.parseMediaType("text/csv"));
        headers.setContentLength(csvBytes.length);

        return ResponseEntity.ok()
                .headers(headers)
                .body(csvBytes);
    }

    // Save single employee with response
    public ResponseEntity<Employee> saveEmployeeResponse(EmployeeDTO dto) {
        Employee employee = Employee.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .salary(dto.getSalary())
                .build();

        Employee savedEmployee = employeeRepository.save(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
    }

    // Save multiple employees with response
    public ResponseEntity<List<Employee>> saveEmployeesResponse(List<EmployeeDTO> dtos) {
        List<Employee> employees = dtos.stream()
                .map(dto -> Employee.builder()
                        .firstName(dto.getFirstName())
                        .lastName(dto.getLastName())
                        .email(dto.getEmail())
                        .salary(dto.getSalary())
                        .build())
                .collect(Collectors.toList());

        List<Employee> savedEmployees = employeeRepository.saveAll(employees);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployees);
    }

    // Get all employees with response
    public ResponseEntity<List<Employee>> getAllEmployeesResponse() {
        List<Employee> employees = employeeRepository.findAll();
        return ResponseEntity.ok(employees);
    }

    // Keep original methods for internal use if needed
    public byte[] getEmployeeCSV() {
        List<Employee> employees = employeeRepository.findAll();
        Map<String, Function<Employee, Object>> columns = new LinkedHashMap<>();
        columns.put("ID", Employee::getId);
        columns.put("First Name", Employee::getFirstName);
        columns.put("Last Name", Employee::getLastName);
        columns.put("Email", Employee::getEmail);
        columns.put("Salary", Employee::getSalary);
        return CSVExporter.convertToCSV(employees, columns);
    }

    public Employee saveEmployee(EmployeeDTO dto) {
        Employee employee = Employee.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .salary(dto.getSalary())
                .build();
        return employeeRepository.save(employee);
    }

    public List<Employee> saveEmployees(List<EmployeeDTO> dtos) {
        List<Employee> employees = dtos.stream()
                .map(dto -> Employee.builder()
                        .firstName(dto.getFirstName())
                        .lastName(dto.getLastName())
                        .email(dto.getEmail())
                        .salary(dto.getSalary())
                        .build())
                .collect(Collectors.toList());
        return employeeRepository.saveAll(employees);
    }
}
