
package com.ro.lms_tuc.Dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentReqDto {

    @NotBlank(message = "Student name is required")
    @Size(min = 2, max = 50, message = "Student name must be between 2 and 50 characters")
    private String studentName;

    @NotBlank(message = "Student surname is required")
    @Size(min = 2, max = 50, message = "Student surname must be between 2 and 50 characters")
    private String studentSirname;

    @Min(value = 3, message = "Student age must be at least 3")
    @Max(value = 100, message = "Student age cannot exceed 100")
    private int studentAge;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email address")
    private String studentEmail;

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 20, message = "Password must be between 8 and 20 characters")
    private String studentPassword;

    @NotBlank(message = "Gender is required")
    private String gender;

    @Min(value = 1, message = "Class must be at least 1")
    @Max(value = 12, message = "Class cannot exceed 12")
    private int studentClass;

    @NotBlank(message = "Division is required")
    @Pattern(regexp = "^[A-Za-z]$", message = "Division must be a single letter")
    private String studentDivision;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Enter a valid 10-digit Indian mobile number")
    private String studentPhone;

    @NotBlank(message = "Address is required")
    @Size(min = 5, max = 200, message = "Address must be between 5 and 200 characters")
    private String studentAddress;

    @NotNull(message = "Student skills cannot be null")
    @Size(min = 1, message = "Please add at least one skill")
    private String[] studentSkill;


    @Column(length = 2048)
    private String studentImage;


    private boolean studentIsActive;
}
