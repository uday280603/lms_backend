
package com.ro.lms_tuc.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "teacher")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long teacherId;

    private String teacherName;
    private String teacherSurname;
    private String teacherEmail;
    private String teacherPassword;
    private String teacherPhone;
    private String teacherGender;
    private String teacherQualification;
    private int teacherExperience;
    private String teacherSpecialization;
    private String teacherAddress;

    @Column(length = 2048)
    private String teacherImage;

    private boolean teacherIsActive;
}
