package com.ro.lms_tuc.Repository;

import com.ro.lms_tuc.Entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
    Page<Student> findAllByOrderByStudentIdDesc(Pageable pageable);
}
