
package com.ro.lms_tuc.Repository;

import com.ro.lms_tuc.Entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    List<Teacher> findByTeacherNameContainingIgnoreCase(String teacherName);

    List<Teacher> findByTeacherEmailContainingIgnoreCase(String teacherEmail);

    List<Teacher> findByTeacherSpecializationContainingIgnoreCase(String specialization);

    boolean existsByTeacherEmail(String teacherEmail);
}
