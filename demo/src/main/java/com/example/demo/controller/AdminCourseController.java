package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping; // THÊM IMPORT
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.Course;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.service.CourseService;

@Controller
@RequestMapping("/admin/courses")
public class AdminCourseController {
    @Autowired
    private CourseService courseService;

    @Autowired
    private CategoryRepository categoryRepository; // TIÊM REPOSITORY VÀO ĐÂY

    @GetMapping
    public String listCourses(Model model) {
        // Truyền size là 100 để Admin thấy hết tất cả các khóa học hiện có
        model.addAttribute("courses", courseService.getCourses(null, 0, 100).getContent());
        return "admin/course-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("course", new Course());
        // QUAN TRỌNG: Gửi danh sách category sang view
        model.addAttribute("categories", categoryRepository.findAll()); 
        return "admin/course-form";
    }

    @PostMapping("/save")
    public String saveCourse(@ModelAttribute("course") Course course) {
        courseService.saveCourse(course);
        return "redirect:/admin/courses";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        // QUAN TRỌNG: Gửi danh sách category sang view để sửa
        model.addAttribute("categories", categoryRepository.findAll());
        return "admin/course-form";
    }

    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable("id") Long id) {
        courseService.deleteCourse(id);
        return "redirect:/admin/courses";
    }
}