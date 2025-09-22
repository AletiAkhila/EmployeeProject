package com.example.Employee;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController
{
    @Autowired EmployeeService employeeService;
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployeeDetails()
    {
        //return employeeService.getAllEmployeeDetails();
        return ResponseEntity.ok(employeeService.getAllEmployeeDetails());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id)
    {
        Employee emp = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(emp);
        //return employeeService.getEmployeeById(id);
                //.map(ResponseEntity.ok);
               // .orElse(ResponseEntity.notFound().build());

    }
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee)
    {
       // return employeeService.creteEmployee(employee);
        Employee savedEmp = employeeService.creteEmployee(employee);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                //.header("Location","/employees"+savedEmp.getId())
                .body(savedEmp);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeDetail(@PathVariable Long id)
    {
        employeeService.deleteEmployeeDetail(id);
        return ResponseEntity.noContent().build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployeeDetails(@Valid @RequestBody Employee employee, @PathVariable Long id)
    {
        Employee updated = employeeService.updateEmployeeDetails(id,employee);
        return ResponseEntity.ok(updated);
//        return employeeService.updateEmployeeDetails(id,employee)
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
    }
}
