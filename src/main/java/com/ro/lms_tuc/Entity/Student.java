package com.ro.lms_tuc.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "student")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
    private String studentName;
    private String studentSirname;
    private int studentAge;
    private int studentClass;
    private String studentDivision;
    private String studentEmail;
    private String studentPassword;
    private String gender;
    private String studentPhone;
    private String studentAddress;
    private String[] studentSkill;

    @Column(length = 2048)
    private String studentImage;
    private boolean studentIsActive;




}
