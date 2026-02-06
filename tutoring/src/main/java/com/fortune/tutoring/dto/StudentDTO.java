package com.fortune.tutoring.dto;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentDTO {

    private Long id;
    
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;
    
    @NotBlank(message = "Student ID is required")
    private String studentId;
    
    @NotBlank(message = "University is required")
    private String university;
    
    @NotBlank(message = "Major is required")
    private String major;
    
    @NotNull(message = "Year of study is required")
    @Min(value = 1, message = "Year of study must be at least 1")
    @Max(value = 10, message = "Year of study cannot exceed 10")
    private Integer yearOfStudy;
    
    @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Phone number should be valid")
    private String phoneNumber;
    
    @NotBlank(message = "Education level is required")
    @Pattern(regexp = "UNDERGRADUATE|POSTGRADUATE|DOCTORATE", 
             message = "Education level must be UNDERGRADUATE, POSTGRADUATE, or DOCTORATE")
    private String educationLevel;
    
    @DecimalMin(value = "0.0", message = "GPA must be at least 0.0")
    @DecimalMax(value = "4.0", message = "GPA cannot exceed 4.0")
    private Double gpa;
    
    private LocalDateTime enrollmentDate;
    
    private LocalDateTime expectedGraduation;
    
    private String address;
    
    private String emergencyContact;
    
    private String emergencyPhone;
    
    private Boolean active;
    
    private String notes;
    
    private LocalDateTime createdAt;
    
    private LocalDateTime updatedAt;

}
