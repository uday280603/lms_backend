
package com.ro.lms_tuc.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TeacherResDto {

    private Long teacherId;
    private String teacherName;
    private String teacherSurname;
    private String teacherEmail;
    private String teacherPhone;
    private String teacherGender;
    private String teacherQualification;
    private int teacherExperience;
    private String teacherSpecialization;
    private String teacherAddress;
    private String teacherImage;
    private boolean teacherIsActive;
}
