
package com.ro.lms_tuc.Dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StudentUpdateReqDto {

    @NotBlank
    private String studentName;

    @NotBlank
    private String studentSirname;

    @NotNull
    private Integer studentAge;

    @NotNull
    private Integer studentClass;

    @NotBlank
    private String studentDivision;

    @NotBlank
    private String gender;

    @Email
    @NotBlank
    private String studentEmail;

    @NotBlank
    private String studentPhone;

    private String studentAddress;

    private String[] studentSkill;


    @Column(length = 2048)
    private String studentImage;
    private boolean studentIsActive;
}
