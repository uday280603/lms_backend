package com.ro.lms_tuc.Repository;

import com.ro.lms_tuc.Entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByStudentNameContainingIgnoreCase(String studentName);

    List<Student> findByStudentEmailContainingIgnoreCase(String studentEmail);

    List<Student> findByStudentClass(Integer studentClass);
}