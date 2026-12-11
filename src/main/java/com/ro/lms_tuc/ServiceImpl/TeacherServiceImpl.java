
package com.ro.lms_tuc.ServiceImpl;

import com.ro.lms_tuc.Dto.TeacherReqDto;
import com.ro.lms_tuc.Dto.TeacherResDto;
import com.ro.lms_tuc.Dto.TeacherUpdateReqDto;
import com.ro.lms_tuc.Entity.Teacher;
import com.ro.lms_tuc.Repository.TeacherRepository;
import com.ro.lms_tuc.Service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    // CREATE TEACHER
    @Override
    public TeacherResDto createTeacher(TeacherReqDto teacher) {

        if (teacherRepository.existsByTeacherEmail(teacher.getTeacherEmail())) {
            throw new RuntimeException("Teacher email already exists!");
        }

        Teacher newTeacher = new Teacher();

        newTeacher.setTeacherName(teacher.getTeacherName());
        newTeacher.setTeacherSurname(teacher.getTeacherSurname());
        newTeacher.setTeacherEmail(teacher.getTeacherEmail());
        newTeacher.setTeacherPassword(teacher.getTeacherPassword());
        newTeacher.setTeacherPhone(teacher.getTeacherPhone());
        newTeacher.setTeacherGender(teacher.getTeacherGender());
        newTeacher.setTeacherQualification(teacher.getTeacherQualification());
        newTeacher.setTeacherExperience(teacher.getTeacherExperience());
        newTeacher.setTeacherSpecialization(teacher.getTeacherSpecialization());
        newTeacher.setTeacherAddress(teacher.getTeacherAddress());
        newTeacher.setTeacherImage(teacher.getTeacherImage());
        newTeacher.setTeacherIsActive(teacher.isTeacherIsActive());

        Teacher savedTeacher = teacherRepository.save(newTeacher);

        return convertToDto(savedTeacher);
    }

    // GET ALL TEACHERS
    @Override
    public List<TeacherResDto> getAllTeachers() {

        List<Teacher> teachers = teacherRepository.findAll(
                Sort.by(Sort.Direction.DESC, "teacherId")
        );

        return teachers.stream()
                .map(this::convertToDto)
                .toList();
    }

    // GET TEACHER BY ID
    @Override
    public TeacherResDto getTeacherById(Long teacherId) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException(
                        "Teacher not found with ID: " + teacherId
                ));

        return convertToDto(teacher);
    }

    @Override
    public TeacherResDto updateTeacher(
            Long teacherId,
            TeacherUpdateReqDto teacher) {

        Teacher existingTeacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException(
                        "Teacher not found with ID: " + teacherId
                ));

        // Check duplicate email only if email is changed
        if (!existingTeacher.getTeacherEmail().equalsIgnoreCase(
                teacher.getTeacherEmail())) {

            if (teacherRepository.existsByTeacherEmail(teacher.getTeacherEmail())) {
                throw new RuntimeException("Teacher email already exists!");
            }
        }

        existingTeacher.setTeacherName(teacher.getTeacherName());
        existingTeacher.setTeacherSurname(teacher.getTeacherSurname());
        existingTeacher.setTeacherEmail(teacher.getTeacherEmail());
        existingTeacher.setTeacherPhone(teacher.getTeacherPhone());
        existingTeacher.setTeacherGender(teacher.getTeacherGender());
        existingTeacher.setTeacherQualification(teacher.getTeacherQualification());
        existingTeacher.setTeacherExperience(teacher.getTeacherExperience());
        existingTeacher.setTeacherSpecialization(teacher.getTeacherSpecialization());
        existingTeacher.setTeacherAddress(teacher.getTeacherAddress());
        existingTeacher.setTeacherImage(teacher.getTeacherImage());
        existingTeacher.setTeacherIsActive(teacher.isTeacherIsActive());

        Teacher updatedTeacher = teacherRepository.save(existingTeacher);

        return convertToDto(updatedTeacher);
    }

    // DELETE TEACHER
    @Override
    public void deleteTeacher(Long teacherId) {

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException(
                        "Teacher not found with ID: " + teacherId
                ));

        teacherRepository.delete(teacher);
    }

    // PAGINATION
    @Override
    public Page<TeacherResDto> getAllTeachersWithPagination(
            int page,
            int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC, "teacherId")
        );

        Page<Teacher> teachers = teacherRepository.findAll(pageable);

        return teachers.map(this::convertToDto);
    }

    // SEARCH TEACHERS
    @Override
    public List<TeacherResDto> searchTeachers(String field, String value) {

        List<Teacher> teachers;

        switch (field.toLowerCase()) {

            case "name":
                teachers = teacherRepository
                        .findByTeacherNameContainingIgnoreCase(value);
                break;

            case "email":
                teachers = teacherRepository
                        .findByTeacherEmailContainingIgnoreCase(value);
                break;

            case "specialization":
                teachers = teacherRepository
                        .findByTeacherSpecializationContainingIgnoreCase(value);
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid search field. Use name, email or specialization"
                );
        }

        return teachers.stream()
                .map(this::convertToDto)
                .toList();
    }


    private TeacherResDto convertToDto(Teacher teacher) {

        TeacherResDto dto = new TeacherResDto();

        dto.setTeacherId(teacher.getTeacherId());
        dto.setTeacherName(teacher.getTeacherName());
        dto.setTeacherSurname(teacher.getTeacherSurname());
        dto.setTeacherEmail(teacher.getTeacherEmail());
        dto.setTeacherPhone(teacher.getTeacherPhone());
        dto.setTeacherGender(teacher.getTeacherGender());
        dto.setTeacherQualification(teacher.getTeacherQualification());
        dto.setTeacherExperience(teacher.getTeacherExperience());
        dto.setTeacherSpecialization(teacher.getTeacherSpecialization());
        dto.setTeacherAddress(teacher.getTeacherAddress());
        dto.setTeacherImage(teacher.getTeacherImage());
        dto.setTeacherIsActive(teacher.isTeacherIsActive());

        return dto;
    }
}
