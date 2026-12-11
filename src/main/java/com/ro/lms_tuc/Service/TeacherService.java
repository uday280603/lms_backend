
package com.ro.lms_tuc.Service;

import com.ro.lms_tuc.Dto.TeacherReqDto;
import com.ro.lms_tuc.Dto.TeacherResDto;
import com.ro.lms_tuc.Dto.TeacherUpdateReqDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TeacherService {

    // Create Teacher
    TeacherResDto createTeacher(TeacherReqDto teacher);

    // Get All Teachers
    List<TeacherResDto> getAllTeachers();

    // Get Teacher By ID
    TeacherResDto getTeacherById(Long teacherId);

    // Update Teacher
    TeacherResDto updateTeacher(Long teacherId, TeacherUpdateReqDto teacher);

    // Delete Teacher
    void deleteTeacher(Long teacherId);

    // Pagination
    Page<TeacherResDto> getAllTeachersWithPagination(int page, int size);

    // Search Teacher
    List<TeacherResDto> searchTeachers(String field, String value);
}
