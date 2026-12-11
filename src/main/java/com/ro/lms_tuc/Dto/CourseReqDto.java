
package com.ro.lms_tuc.Dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseReqDto {

    @NotBlank(message = "Course name is required")
    private String courseName;

    @NotBlank(message = "Course description is required")
    private String courseDescription;

    @NotBlank(message = "Course duration is required")
    private String courseDuration;

    @NotNull(message = "Course fee is required")
    @PositiveOrZero(message = "Course fee cannot be negative")
    private Double courseFee;

    @NotBlank(message = "Course category is required")
    private String courseCategory;

    @NotBlank(message = "Course level is required")
    private String courseLevel;

    private String courseImage;

    private boolean courseIsActive;

    @NotNull(message = "Teacher ID is required")
    @Positive(message = "Teacher ID must be greater than zero")
    private Long teacherId;
}
