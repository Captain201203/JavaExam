package com.example.demo.service;

import com.example.demo.entity.Course;
import com.example.demo.entity.Enrollment;
import com.example.demo.entity.Student;
import com.example.demo.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class EnrollmentService {
    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public void enroll(Student student, Course course) {
        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnroll_date(LocalDate.now());
        enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getMyCourses(Long studentId) {
        // Gọi tên hàm mới đã dùng @Query ở trên
        return enrollmentRepository.findByStudentId(studentId);
    }
}