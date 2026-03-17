package com.example.demo.repository;

import com.example.demo.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    // CẬP NHẬT DÒNG NÀY:
    // Thêm Pageable để hỗ trợ phân trang và trả về Page thay vì List
    Page<Course> findByNameContaining(String name, Pageable pageable);
    
    // Nếu bạn có dùng tìm theo CategoryId ở các bài trước thì cũng nên cập nhật:
    Page<Course> findByCategoryId(Long categoryId, Pageable pageable);
}