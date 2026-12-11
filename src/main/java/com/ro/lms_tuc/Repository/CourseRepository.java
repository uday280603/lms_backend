
package com.ro.lms_tuc.Repository;

import com.ro.lms_tuc.Entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByCourseNameContainingIgnoreCase(String courseName);

    List<Course> findByCourseCategoryContainingIgnoreCase(String courseCategory);

    List<Course> findByCourseLevelContainingIgnoreCase(String courseLevel);

    List<Course> findByTeacher_TeacherId(Long teacherId);
}
