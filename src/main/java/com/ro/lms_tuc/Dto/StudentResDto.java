package com.ro.lms_tuc.Dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentResDto {


    private Long studentId;
    private String studentName;
    private String studentSirname;
    private int studentAge;
    private String studentEmail;
    private String gender;
    private int studentClass;
    private String studentDivision;
    private String studentPhone;
    private String studentAddress;
    private String[] studentSkill;
    private String studentImage;
    private boolean studentIsActive;

}
