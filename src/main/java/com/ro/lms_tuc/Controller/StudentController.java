
package com.ro.lms_tuc.Controller;

import com.ro.lms_tuc.Dto.ApiResponse;
import com.ro.lms_tuc.Dto.StudentReqDto;
import com.ro.lms_tuc.Dto.StudentResDto;
import com.ro.lms_tuc.Dto.StudentUpdateReqDto;
import com.ro.lms_tuc.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<StudentResDto>> createStudent(
            @Valid @RequestBody StudentReqDto student) {

        StudentResDto savedStudent =
                studentService.createStudentAccount(student);

        ApiResponse<StudentResDto> response = new ApiResponse<>(
                "Student Created Successfully..!",
                savedStudent,
                true
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<StudentResDto>>> getAll() {

        List<StudentResDto> getAllStudents = studentService.getAllStudents();

        ApiResponse<List<StudentResDto>> response = new ApiResponse<>(
                "List of All Student",
                getAllStudents,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/get/{studentId}")
    public ResponseEntity<ApiResponse<StudentResDto>> getStudentById(
            @PathVariable Long studentId) {

        StudentResDto getStudent =
                studentService.getStudentById(studentId);

        ApiResponse<StudentResDto> response = new ApiResponse<>(
                "Student data fetch successfully..!",
                getStudent,
                true
        );

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/update/{studentId}")
    public ResponseEntity<ApiResponse<StudentResDto>> updateStudent(
            @PathVariable Long studentId,
            @Valid @RequestBody StudentUpdateReqDto student) {

        StudentResDto updatedStudent =
                studentService.updatedStudent(studentId, student);

        ApiResponse<StudentResDto> response = new ApiResponse<>(
                "Student updated successfully...!",
                updatedStudent,
                true
        );

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @DeleteMapping("/delete/{studentId}")
    public ResponseEntity<ApiResponse<String>> deleteStudent(
            @PathVariable Long studentId) {

        studentService.deleteStudent(studentId);

        ApiResponse<String> response = new ApiResponse<>(
                "Student deleted successfully...!",
                "Deleted student ID: " + studentId,
                true
        );

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @GetMapping("/pagination")
    public ResponseEntity<ApiResponse<Page<StudentResDto>>> getStudentsByPagination(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Page<StudentResDto> students =
                studentService.getAllStudentsWithPagination(page, size);

        return ResponseEntity.ok(
                new ApiResponse<>("Students fetched successfully", students, true)
        );
    }

    // Search Student by Name, Email, or Class
    @GetMapping("/search")
    public ApiResponse<List<StudentResDto>> searchStudents(
            @RequestParam String field,
            @RequestParam String value) {

        List<StudentResDto> students =
                studentService.searchStudents(field, value);

        return new ApiResponse<>(
                "Students found successfully",
                students,
                true
        );
    }
}
