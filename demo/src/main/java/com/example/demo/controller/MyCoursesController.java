package com.example.demo.controller;

import com.example.demo.entity.Enrollment;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MyCoursesController {

    @Autowired
    private EnrollmentService enrollmentService;

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/my-courses")
    public String viewMyCourses(Model model, @AuthenticationPrincipal UserDetails userDetails) {
        // 1. Tìm Student từ username đang đăng nhập
        Student student = studentRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2. Lấy danh sách Enrollment
        List<Enrollment> enrollments = enrollmentService.getMyCourses(student.getStudent_id());

        model.addAttribute("enrollments", enrollments);
        return "student/my-courses"; // Trả về file templates/student/my-courses.html
    }
}