
package com.ro.lms_tuc.ServiceImpl;

import com.ro.lms_tuc.Dto.CourseReqDto;
import com.ro.lms_tuc.Dto.CourseResDto;
import com.ro.lms_tuc.Entity.Course;
import com.ro.lms_tuc.Entity.Teacher;
import com.ro.lms_tuc.Repository.CourseRepository;
import com.ro.lms_tuc.Repository.TeacherRepository;
import com.ro.lms_tuc.Service.CourseService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    // CREATE COURSE
    @Override
    public CourseResDto createCourse(CourseReqDto courseReqDto) {

        Teacher teacher = teacherRepository.findById(courseReqDto.getTeacherId())
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        Course course = new Course();

        course.setCourseName(courseReqDto.getCourseName());
        course.setCourseDescription(courseReqDto.getCourseDescription());
        course.setCourseDuration(courseReqDto.getCourseDuration());
        course.setCourseFee(courseReqDto.getCourseFee());
        course.setCourseCategory(courseReqDto.getCourseCategory());
        course.setCourseLevel(courseReqDto.getCourseLevel());
        course.setCourseImage(courseReqDto.getCourseImage());
        course.setCourseIsActive(courseReqDto.isCourseIsActive());
        course.setTeacher(teacher);

        Course savedCourse = courseRepository.save(course);

        return convertToDto(savedCourse);
    }

    // GET ALL COURSES
    @Override
    public List<CourseResDto> getAllCourses() {

        return courseRepository.findAll(Sort.by(Sort.Direction.DESC, "courseId"))
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // GET COURSE BY ID
    @Override
    public CourseResDto getCourseById(Long courseId) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        return convertToDto(course);
    }

    // UPDATE COURSE
    @Override
    public CourseResDto updateCourse(Long courseId, CourseReqDto courseReqDto) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        Teacher teacher = teacherRepository.findById(courseReqDto.getTeacherId())
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        course.setCourseName(courseReqDto.getCourseName());
        course.setCourseDescription(courseReqDto.getCourseDescription());
        course.setCourseDuration(courseReqDto.getCourseDuration());
        course.setCourseFee(courseReqDto.getCourseFee());
        course.setCourseCategory(courseReqDto.getCourseCategory());
        course.setCourseLevel(courseReqDto.getCourseLevel());
        course.setCourseImage(courseReqDto.getCourseImage());
        course.setCourseIsActive(courseReqDto.isCourseIsActive());
        course.setTeacher(teacher);

        Course updatedCourse = courseRepository.save(course);

        return convertToDto(updatedCourse);
    }

    // DELETE COURSE
    @Override
    public void deleteCourse(Long courseId) {

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        courseRepository.delete(course);
    }

    // PAGINATION
    @Override
    public Page<CourseResDto> getAllCoursesWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC, "courseId")
        );

        return courseRepository.findAll(pageable)
                .map(this::convertToDto);
    }

    // SEARCH COURSES
    @Override
    public List<CourseResDto> searchCourses(String field, String value) {

        List<Course> courses;

        switch (field.toLowerCase()) {

            case "name":
                courses = courseRepository
                        .findByCourseNameContainingIgnoreCase(value);
                break;

            case "category":
                courses = courseRepository
                        .findByCourseCategoryContainingIgnoreCase(value);
                break;

            case "level":
                courses = courseRepository
                        .findByCourseLevelContainingIgnoreCase(value);
                break;

            default:
                throw new IllegalArgumentException("Invalid search field");
        }

        return courses.stream()
                .map(this::convertToDto)
                .toList();
    }

    // GET COURSES BY TEACHER ID
    @Override
    public List<CourseResDto> getCoursesByTeacherId(Long teacherId) {

        if (!teacherRepository.existsById(teacherId)) {
            throw new RuntimeException("Teacher not found");
        }

        return courseRepository.findByTeacher_TeacherId(teacherId)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    // ENTITY TO RESPONSE DTO
    private CourseResDto convertToDto(Course course) {

        CourseResDto dto = new CourseResDto();

        dto.setCourseId(course.getCourseId());
        dto.setCourseName(course.getCourseName());
        dto.setCourseDescription(course.getCourseDescription());
        dto.setCourseDuration(course.getCourseDuration());
        dto.setCourseFee(course.getCourseFee());
        dto.setCourseCategory(course.getCourseCategory());
        dto.setCourseLevel(course.getCourseLevel());
        dto.setCourseImage(course.getCourseImage());
        dto.setCourseIsActive(course.isCourseIsActive());

        dto.setTeacherId(course.getTeacher().getTeacherId());
        dto.setTeacherName(course.getTeacher().getTeacherName());
        dto.setTeacherSurname(course.getTeacher().getTeacherSurname());

        return dto;
    }
}
