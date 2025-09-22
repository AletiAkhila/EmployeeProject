package com.example.Employee;

import com.example.Employee.Exception.EmployeeNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService
{
    @Autowired EmployeeRepository employeeRepository;
    public List<Employee> getAllEmployeeDetails()
    {
        return employeeRepository.findAll();
    }
    public Employee getEmployeeById(Long id)
    {
        return employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException(id));
    }
    public void deleteEmployeeDetail(Long id)
    {
        Employee emp = employeeRepository.findById(id)
                .orElseThrow(()-> new EmployeeNotFoundException(id));
        employeeRepository.delete(emp);
    }
    public Employee creteEmployee(Employee employee)
    {
        return employeeRepository.save(employee);
    }
    public Employee updateEmployeeDetails(Long id, Employee employeeDetails)
    {
        Employee existing = employeeRepository.findById(id)
                .orElseThrow(()-> new EmployeeNotFoundException(id));
        existing.setName(employeeDetails.getName());
        existing.setAge(employeeDetails.getAge());
        existing.setDepartment(employeeDetails.getDepartment());
        existing.setSalary(employeeDetails.getSalary());
        return employeeRepository.save(existing);
    }
}
