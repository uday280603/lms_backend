
package com.ro.lms_tuc.ServiceImpl;
import com.ro.lms_tuc.Dto.StudentReqDto;
import com.ro.lms_tuc.Dto.StudentResDto;
import com.ro.lms_tuc.Dto.StudentUpdateReqDto;
import com.ro.lms_tuc.Entity.Student;
import com.ro.lms_tuc.Repository.StudentRepository;
import com.ro.lms_tuc.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;


    @Override
    public StudentResDto createStudentAccount(StudentReqDto student) {

        Student newStudent = new Student();

        newStudent.setStudentName(student.getStudentName());
        newStudent.setStudentSirname(student.getStudentSirname());
        newStudent.setStudentAge(student.getStudentAge());
        newStudent.setStudentClass(student.getStudentClass());
        newStudent.setStudentDivision(student.getStudentDivision());
        newStudent.setStudentEmail(student.getStudentEmail());
        newStudent.setStudentPassword(student.getStudentPassword());
        newStudent.setGender(student.getGender());
        newStudent.setStudentPhone(student.getStudentPhone());
        newStudent.setStudentAddress(student.getStudentAddress());
        newStudent.setStudentSkill(student.getStudentSkill());
        newStudent.setStudentImage(student.getStudentImage());
        newStudent.setStudentIsActive(student.isStudentIsActive());

        Student savedStudent = studentRepository.save(newStudent);

        return convertToDto(savedStudent);
    }


    @Override
    public List<StudentResDto> getAllStudents() {

        List<Student> getAll = studentRepository.findAll(
                Sort.by(Sort.Direction.DESC, "studentId")
        );

        return getAll.stream()
                .map(this::convertToDto)
                .toList();
    }
    @Override
    public StudentResDto getStudentById(Long studentId) {

        Student getStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException(
                        "No Student found with id " + studentId + " ...!"
                ));

        return convertToDto(getStudent);
    }

    @Override
    public StudentResDto updatedStudent(
            Long studentId,
            StudentUpdateReqDto student) {

        Student existingStudent = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException(
                        "Student Not Found with ID: " + studentId
                ));

        existingStudent.setStudentName(student.getStudentName());
        existingStudent.setStudentSirname(student.getStudentSirname());
        existingStudent.setStudentAge(student.getStudentAge());
        existingStudent.setStudentClass(student.getStudentClass());
        existingStudent.setStudentDivision(student.getStudentDivision());
        existingStudent.setStudentEmail(student.getStudentEmail());
        existingStudent.setGender(student.getGender());
        existingStudent.setStudentPhone(student.getStudentPhone());
        existingStudent.setStudentAddress(student.getStudentAddress());
        existingStudent.setStudentSkill(student.getStudentSkill());
        existingStudent.setStudentImage(student.getStudentImage());
        existingStudent.setStudentIsActive(student.isStudentIsActive());
        Student updatedStudent = studentRepository.save(existingStudent);

        return convertToDto(updatedStudent);
    }

    @Override
    public void deleteStudent(Long studentId) {

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException(
                        "Student not found with ID: " + studentId
                ));

        studentRepository.delete(student);
    }

    @Override
    public Page<StudentResDto> getAllStudentsWithPagination(
            int pageNumber,
            int pageSize) {

        Pageable pageable = PageRequest.of(
                pageNumber,
                pageSize,
                Sort.by(Sort.Direction.DESC, "studentId")
        );

        Page<Student> students = studentRepository.findAll(pageable);

        return students.map(this::convertToDto);
    }

    @Override
    public Page<StudentResDto> getStudentsByPagination(int page, int size) {

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(Sort.Direction.DESC, "studentId")
        );

        Page<Student> students = studentRepository.findAll(pageable);

        return students.map(this::convertToDto);
    }

    private StudentResDto convertToDto(Student student) {

        StudentResDto dto = new StudentResDto();

        dto.setStudentId(student.getStudentId());
        dto.setStudentName(student.getStudentName());
        dto.setStudentSirname(student.getStudentSirname());
        dto.setStudentAge(student.getStudentAge());
        dto.setStudentClass(student.getStudentClass());
        dto.setStudentDivision(student.getStudentDivision());
        dto.setStudentEmail(student.getStudentEmail());
        dto.setGender(student.getGender());
        dto.setStudentPhone(student.getStudentPhone());
        dto.setStudentAddress(student.getStudentAddress());
        dto.setStudentSkill(student.getStudentSkill());
        dto.setStudentImage(student.getStudentImage());
        dto.setStudentIsActive(student.isStudentIsActive());

        return dto;
    }

    @Override
    public List<StudentResDto> searchStudents(String field, String value) {
        List<Student> students;
        switch (field.toLowerCase()) {
            case "name":
                students = studentRepository
                        .findByStudentNameContainingIgnoreCase(value);
                break;

            case "email":
                students = studentRepository
                        .findByStudentEmailContainingIgnoreCase(value);
                break;

            case "class":
                try {
                    Integer studentClass = Integer.parseInt(value);
                    students = studentRepository.findByStudentClass(studentClass);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException(
                            "Class must be a valid number"
                    );
                }
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid search field. Use Name, Email, or Class"
                );
        }
        return students.stream()
                .map(this::convertToDto)
                .toList();
    }
}
