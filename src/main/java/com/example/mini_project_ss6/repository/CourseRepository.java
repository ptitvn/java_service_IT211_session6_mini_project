package com.example.mini_project_ss6.repository;


import com.example.mini_project_ss6.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
