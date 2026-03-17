package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;

@Controller
public class HomeController {
    @Autowired
    private CourseService courseService;

    @GetMapping({"/", "/home", "/courses"})
    public String viewHomePage(Model model, 
                            @RequestParam(value = "keyword", required = false) String keyword,
                            @RequestParam(value = "page", defaultValue = "0") int page) {
        // Thêm tham số '5' vào cuối để lấy 5 bản ghi mỗi trang
        Page<Course> coursePage = courseService.getCourses(keyword, page, 5); 
        
        model.addAttribute("courses", coursePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());
        model.addAttribute("keyword", keyword);
        
        return "home";
    }
}