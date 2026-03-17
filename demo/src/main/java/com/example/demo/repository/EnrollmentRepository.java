package com.example.demo.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.Enrollment;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    // Sử dụng Query để tránh việc Spring đoán sai tên thuộc tính
    @Query("SELECT e FROM Enrollment e WHERE e.student.student_id = :studentId")
    List<Enrollment> findByStudentId(@Param("studentId") Long studentId);
    
    List<Enrollment> findByCourse_Id(Long courseId);
}