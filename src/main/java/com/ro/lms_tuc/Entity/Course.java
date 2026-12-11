
package com.ro.lms_tuc.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "course")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long courseId;

    private String courseName;

    @Column(length = 2000)
    private String courseDescription;

    private String courseDuration;

    private Double courseFee;

    private String courseCategory;

    private String courseLevel;

    @Column(length = 2048)
    private String courseImage;

    private boolean courseIsActive;

    // Many courses can belong to one teacher
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;
}
