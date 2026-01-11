package com.codingshuttle.springbootwebtutorial.springbootwebtutorial.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/* This DTO will be used to trasfer the employee data from your client to the controller */
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class EmployeeDTO {

    private Long id;
    @NotBlank(message = "required field in employee: name")
    @Size(min = 3, max = 10, message = "Number of characters in name should be between 3 to 10")
    private String name;
    private String email;
    @Max(value = 80, message = "Age should not be greater than 80")
    @Min(value = 18, message = "Age should not be less than 18")
    private Integer age;
    @NotBlank(message = "role of employee cannot be empty")
    @Pattern(regexp = "^(ADMIN|USER)$", message = "Role of the employee must be either USER or ADMIN")
    private String role; // ADMIN USER
    @PastOrPresent       // validates that the date is in the past or present, also there exists @Past, @Future & @FutureOrPresent
    private LocalDate dateOfJoining;
    private Boolean isActive;
    @NotNull(message = "Salary of employee cannot be null")
    @Positive(message = "Salary must be positive value") // there is also @PositiveOrZero
    private Integer salary;


}
