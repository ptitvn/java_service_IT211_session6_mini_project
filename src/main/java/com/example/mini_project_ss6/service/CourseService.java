package com.example.mini_project_ss6.service;

import com.example.mini_project_ss6.dto.CourseRequestDTO;
import com.example.mini_project_ss6.dto.CourseResponseDTO;
import com.example.mini_project_ss6.entity.Course;
import com.example.mini_project_ss6.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public Page<CourseResponseDTO> getAll(int page, int size, String sort) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sort));
        return courseRepository.findAll(pageable)
                .map(c -> new CourseResponseDTO(c.getId(), c.getName(), c.getDescription(), c.getPrice(), c.getImageUrl()));
    }

    public CourseResponseDTO getById(Long id) {
        Course c = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        return new CourseResponseDTO(c.getId(), c.getName(), c.getDescription(), c.getPrice(), c.getImageUrl());
    }

    public CourseResponseDTO create(CourseRequestDTO dto) {
        Course c = new Course(dto.getName(), dto.getDescription(), dto.getPrice());
        Course saved = courseRepository.save(c);
        return new CourseResponseDTO(saved.getId(), saved.getName(), saved.getDescription(), saved.getPrice(), saved.getImageUrl());
    }

    public CourseResponseDTO update(Long id, CourseRequestDTO dto) {
        Course c = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        c.setName(dto.getName());
        c.setDescription(dto.getDescription());
        c.setPrice(dto.getPrice());
        Course saved = courseRepository.save(c);
        return new CourseResponseDTO(saved.getId(), saved.getName(), saved.getDescription(), saved.getPrice(), saved.getImageUrl());
    }

    public void delete(Long id) {
        Course c = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        courseRepository.delete(c);
    }
}
