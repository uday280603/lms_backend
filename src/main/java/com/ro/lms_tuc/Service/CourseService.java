
package com.ro.lms_tuc.Service;

import com.ro.lms_tuc.Dto.CourseReqDto;
import com.ro.lms_tuc.Dto.CourseResDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface CourseService {

    CourseResDto createCourse(CourseReqDto course);

    List<CourseResDto> getAllCourses();

    CourseResDto getCourseById(Long courseId);

    CourseResDto updateCourse(Long courseId, CourseReqDto course);

    void deleteCourse(Long courseId);

    Page<CourseResDto> getAllCoursesWithPagination(int page, int size);

    List<CourseResDto> searchCourses(String field, String value);

    List<CourseResDto> getCoursesByTeacherId(Long teacherId);
}
