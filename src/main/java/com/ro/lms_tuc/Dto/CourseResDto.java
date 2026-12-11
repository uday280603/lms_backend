
package com.ro.lms_tuc.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseResDto {

    private Long courseId;
    private String courseName;
    private String courseDescription;
    private String courseDuration;
    private Double courseFee;
    private String courseCategory;
    private String courseLevel;
    private String courseImage;
    private boolean courseIsActive;

    private Long teacherId;
    private String teacherName;
    private String teacherSurname;
}
