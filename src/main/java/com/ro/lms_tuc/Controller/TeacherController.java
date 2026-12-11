
package com.ro.lms_tuc.Controller;

import com.ro.lms_tuc.Dto.ApiResponse;
import com.ro.lms_tuc.Dto.TeacherReqDto;
import com.ro.lms_tuc.Dto.TeacherResDto;
import com.ro.lms_tuc.Dto.TeacherUpdateReqDto;
import com.ro.lms_tuc.Service.TeacherService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    // CREATE TEACHER
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<TeacherResDto>> createTeacher(
            @Valid @RequestBody TeacherReqDto teacher) {

        TeacherResDto savedTeacher =
                teacherService.createTeacher(teacher);

        ApiResponse<TeacherResDto> response = new ApiResponse<>(
                "Teacher Created Successfully!",
                savedTeacher,
                true
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // GET ALL TEACHERS
    @GetMapping
    public ResponseEntity<ApiResponse<List<TeacherResDto>>> getAll() {

        List<TeacherResDto> teachers =
                teacherService.getAllTeachers();

        return ResponseEntity.ok(
                new ApiResponse<>("List of All Teachers", teachers, true)
        );
    }

    // GET TEACHER BY ID
    @GetMapping("/get/{teacherId}")
    public ResponseEntity<ApiResponse<TeacherResDto>> getById(
            @PathVariable Long teacherId) {

        TeacherResDto teacher =
                teacherService.getTeacherById(teacherId);

        return ResponseEntity.ok(
                new ApiResponse<>("Teacher fetched successfully", teacher, true)
        );
    }

    // UPDATE TEACHER
    @PutMapping("/update/{teacherId}")
    public ResponseEntity<ApiResponse<TeacherResDto>> updateTeacher(
            @PathVariable Long teacherId,
            @Valid @RequestBody TeacherUpdateReqDto teacher) {

        TeacherResDto updated =
                teacherService.updateTeacher(teacherId, teacher);

        return ResponseEntity.ok(
                new ApiResponse<>("Teacher updated successfully", updated, true)
        );
    }

    // DELETE TEACHER
    @DeleteMapping("/delete/{teacherId}")
    public ResponseEntity<ApiResponse<String>> deleteTeacher(
            @PathVariable Long teacherId) {

        teacherService.deleteTeacher(teacherId);

        return ResponseEntity.ok(
                new ApiResponse<>(
                        "Teacher deleted successfully",
                        "Deleted Teacher ID: " + teacherId,
                        true
                )
        );
    }

    // PAGINATION
    @GetMapping("/pagination")
    public ResponseEntity<ApiResponse<Page<TeacherResDto>>> pagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<TeacherResDto> teachers =
                teacherService.getAllTeachersWithPagination(page, size);

        return ResponseEntity.ok(
                new ApiResponse<>("Teachers fetched successfully", teachers, true)
        );
    }

    // SEARCH TEACHER
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<TeacherResDto>>> search(
            @RequestParam String field,
            @RequestParam String value) {

        List<TeacherResDto> teachers =
                teacherService.searchTeachers(field, value);

        return ResponseEntity.ok(
                new ApiResponse<>("Teachers found successfully", teachers, true)
        );
    }
}
