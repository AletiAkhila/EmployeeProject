package com.example.Employee.Exception;

public class EmployeeNotFoundException extends RuntimeException
{
    public EmployeeNotFoundException(Long id)
    {
        super("Employee with id "+id+" is not found");
    }
}
