
package com.ro.lms_tuc.Controller;

import com.ro.lms_tuc.Dto.ApiResponse;
import com.ro.lms_tuc.Dto.CourseReqDto;
import com.ro.lms_tuc.Dto.CourseResDto;
import com.ro.lms_tuc.Service.CourseService;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    // CREATE COURSE
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<CourseResDto>> createCourse(
            @Valid @RequestBody CourseReqDto course) {

        CourseResDto savedCourse = courseService.createCourse(course);

        ApiResponse<CourseResDto> response = new ApiResponse<>(
                "Course Created Successfully!",
                savedCourse,
                true
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET ALL COURSES
    @GetMapping
    public ResponseEntity<ApiResponse<List<CourseResDto>>> getAllCourses() {

        List<CourseResDto> courses = courseService.getAllCourses();

        return ResponseEntity.ok(
                new ApiResponse<>("List of All Courses", courses, true)
        );
    }

    // GET COURSE BY ID
    @GetMapping("/get/{courseId}")
    public ResponseEntity<ApiResponse<CourseResDto>> getCourseById(
            @PathVariable Long courseId) {

        CourseResDto course = courseService.getCourseById(courseId);

        return ResponseEntity.ok(
                new ApiResponse<>("Course fetched successfully", course, true)
        );
    }

    // UPDATE COURSE
    @PutMapping("/update/{courseId}")
    public ResponseEntity<ApiResponse<CourseResDto>> updateCourse(
            @PathVariable Long courseId,
            @Valid @RequestBody CourseReqDto course) {

        CourseResDto updatedCourse =
                courseService.updateCourse(courseId, course);

        return ResponseEntity.ok(
                new ApiResponse<>("Course updated successfully", updatedCourse, true)
        );
    }

    // DELETE COURSE
    @DeleteMapping("/delete/{courseId}")
    public ResponseEntity<ApiResponse<String>> deleteCourse(
            @PathVariable Long courseId) {

        courseService.deleteCourse(courseId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Course deleted successfully",
                        "Deleted Course ID: " + courseId,
                        true
                )
        );
    }

    // PAGINATION
    @GetMapping("/pagination")
    public ResponseEntity<ApiResponse<Page<CourseResDto>>> pagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<CourseResDto> courses =
                courseService.getAllCoursesWithPagination(page, size);

        return ResponseEntity.ok(
                new ApiResponse<>("Courses fetched successfully", courses, true)
        );
    }

    // SEARCH COURSES
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<CourseResDto>>> search(
            @RequestParam String field,
            @RequestParam String value) {

        List<CourseResDto> courses =
                courseService.searchCourses(field, value);

        return ResponseEntity.ok(
                new ApiResponse<>("Courses found successfully", courses, true)
        );
    }

    // GET COURSES BY TEACHER ID
    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<ApiResponse<List<CourseResDto>>> getCoursesByTeacher(
            @PathVariable Long teacherId) {

        List<CourseResDto> courses =
                courseService.getCoursesByTeacherId(teacherId);

        return ResponseEntity.ok(
                new ApiResponse<>("Teacher courses fetched successfully", courses, true)
        );
    }
}
