package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.repository.CourseRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // ── Read ──────────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + id));
    }

    // ── Create ────────────────────────────────────────────────────────────────

    public Course createCourse(Course course) {
        // Guard: duplicate course code
        if (courseRepository.findByCourseCode(course.getCourseCode()).isPresent()) {
            throw new DataIntegrityViolationException(
                    "A course with code '" + course.getCourseCode() + "' already exists.");
        }
        // Guard: duplicate name
        if (courseRepository.findByName(course.getName()).isPresent()) {
            throw new DataIntegrityViolationException(
                    "A course named '" + course.getName() + "' already exists.");
        }
        return courseRepository.save(course);
    }

    // ── Update ────────────────────────────────────────────────────────────────

    public Course updateCourse(Long id, Course updated) {
        Course existing = getCourseById(id);

        // Duplicate code check (exclude self)
        Optional<Course> byCourseCode = courseRepository.findByCourseCode(updated.getCourseCode());
        if (byCourseCode.isPresent() && !byCourseCode.get().getId().equals(id)) {
            throw new DataIntegrityViolationException(
                    "Another course already uses code '" + updated.getCourseCode() + "'.");
        }

        existing.setName(updated.getName());
        existing.setCourseCode(updated.getCourseCode());
        existing.setCredits(updated.getCredits());
        existing.setDescription(updated.getDescription());
        return courseRepository.save(existing);
    }
}
