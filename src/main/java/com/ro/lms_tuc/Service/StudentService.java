
package com.ro.lms_tuc.Service;

import com.ro.lms_tuc.Dto.StudentReqDto;
import com.ro.lms_tuc.Dto.StudentResDto;
import com.ro.lms_tuc.Dto.StudentUpdateReqDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface StudentService {

    StudentResDto createStudentAccount(StudentReqDto student);

    List<StudentResDto> getAllStudents();

    StudentResDto getStudentById(Long studentId);

    StudentResDto updatedStudent(
            Long studentId,
            StudentUpdateReqDto student
    );

    void deleteStudent(Long studentId);

    Page<StudentResDto> getAllStudentsWithPagination(
            int pageNumber,
            int pageSize
    );

    Page<StudentResDto> getStudentsByPagination(
            int page,
            int size
    );
    List<StudentResDto> searchStudents(String field, String value);
}
