package com.example.demo.controller;

import com.example.demo.entity.Course;
import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.CourseService;
import com.example.demo.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class EnrollmentController {
    @Autowired
    private EnrollmentService enrollmentService;
    @Autowired
    private CourseService courseService;
    @Autowired
    private StudentRepository studentRepository;

    @GetMapping("/enroll/{courseId}")
    public String enrollCourse(@PathVariable Long courseId, @AuthenticationPrincipal UserDetails userDetails) {
        // Lấy thông tin student đang đăng nhập
        Student student = studentRepository.findByUsername(userDetails.getUsername()).orElseThrow();
        Course course = courseService.getCourseById(courseId);
        
        enrollmentService.enroll(student, course);
        return "redirect:/my-courses";
    }
}