
package com.ro.lms_tuc.Dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TeacherReqDto {

    @NotBlank(message = "Teacher name is required")
    private String teacherName;

    @NotBlank(message = "Teacher surname is required")
    private String teacherSurname;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter valid email")
    private String teacherEmail;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be minimum 8 characters")
    private String teacherPassword;

    @NotBlank(message = "Phone number is required")
    private String teacherPhone;

    private String teacherGender;

    @NotBlank(message = "Qualification is required")
    private String teacherQualification;

    @Min(value = 0, message = "Experience cannot be negative")
    private int teacherExperience;

    private String teacherSpecialization;

    private String teacherAddress;

    private String teacherImage;

    private boolean teacherIsActive;
}
