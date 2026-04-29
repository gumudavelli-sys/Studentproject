package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.repository.CourseRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock  CourseRepository courseRepo;
    @InjectMocks CourseService  courseService;

    private Course cs101;

    @BeforeEach
    void setUp() {
        cs101 = new Course("Data Structures", "CS101", 4, "Algorithms");
        cs101.setId(1L);
    }

    // ── getAllCourses ─────────────────────────────────────────────────────────

    @Test
    void getAllCourses_returnsAll() {
        when(courseRepo.findAll()).thenReturn(List.of(cs101));

        List<Course> result = courseService.getAllCourses();

        assertThat(result).hasSize(1).contains(cs101);
        verify(courseRepo).findAll();
    }

    // ── getCourseById ─────────────────────────────────────────────────────────

    @Test
    void getCourseById_found() {
        when(courseRepo.findById(1L)).thenReturn(Optional.of(cs101));

        Course result = courseService.getCourseById(1L);

        assertThat(result.getCourseCode()).isEqualTo("CS101");
    }

    @Test
    void getCourseById_notFound_throws() {
        when(courseRepo.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> courseService.getCourseById(99L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Course not found");
    }

    // ── createCourse ──────────────────────────────────────────────────────────

    @Test
    void createCourse_success() {
        Course newCourse = new Course("Machine Learning", "CS502", 4, "ML basics");
        when(courseRepo.findByCourseCode("CS502")).thenReturn(Optional.empty());
        when(courseRepo.findByName("Machine Learning")).thenReturn(Optional.empty());
        when(courseRepo.save(newCourse)).thenReturn(newCourse);

        Course saved = courseService.createCourse(newCourse);

        assertThat(saved.getName()).isEqualTo("Machine Learning");
        verify(courseRepo).save(newCourse);
    }

    @Test
    void createCourse_duplicateCode_throws() {
        Course dup = new Course("Duplicate", "CS101", 3, "dup");
        when(courseRepo.findByCourseCode("CS101")).thenReturn(Optional.of(cs101));

        assertThatThrownBy(() -> courseService.createCourse(dup))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("CS101");

        verify(courseRepo, never()).save(any());
    }

    // ── updateCourse ──────────────────────────────────────────────────────────

    @Test
    void updateCourse_success() {
        Course updated = new Course("Data Structures Advanced", "CS101", 4, "Advanced");
        when(courseRepo.findById(1L)).thenReturn(Optional.of(cs101));
        when(courseRepo.findByCourseCode("CS101")).thenReturn(Optional.of(cs101));
        when(courseRepo.save(cs101)).thenReturn(cs101);

        Course result = courseService.updateCourse(1L, updated);

        assertThat(result.getName()).isEqualTo("Data Structures Advanced");
    }
}
