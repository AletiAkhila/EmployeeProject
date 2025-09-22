package com.example.Employee;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO )
    private Long id;
    @NotBlank(message = "Name can't be blank ")
    private String name;
    @Min(value = 22, message = "Age must be at least 22")
    @Max(value = 70, message = "Age must not exceed 70")
    private int age;
    @NotBlank(message = "Department cannot be blank/empty")
    private String department;
    @NotNull
    @Positive(message = "enter a positive number")
    private Long salary;

}
