package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.entity.StudentCourseDTO;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock  StudentRepository studentRepo;
    @Mock  CourseRepository  courseRepo;
    @InjectMocks StudentService studentService;

    private Course cs101;
    private Student arjun;

    @BeforeEach
    void setUp() {
        cs101 = new Course("Data Structures", "CS101", 4, "Algorithms");
        cs101.setId(1L);

        arjun = new Student("Arjun", "Sharma", "arjun@example.com", LocalDate.of(2002, 3, 15), cs101);
        arjun.setId(1L);
    }

    // ── getAllStudents ─────────────────────────────────────────────────────────

    @Test
    void getAllStudents_returnsAll() {
        when(studentRepo.findAll()).thenReturn(List.of(arjun));

        List<Student> result = studentService.getAllStudents();

        assertThat(result).hasSize(1);
    }

    // ── createStudent ─────────────────────────────────────────────────────────

    @Test
    void createStudent_success() {
        Student newStudent = new Student("Priya", "Reddy", "priya@example.com",
                                         LocalDate.of(2002, 5, 1), null);
        when(courseRepo.findById(1L)).thenReturn(Optional.of(cs101));
        when(studentRepo.findByEmail("priya@example.com")).thenReturn(Optional.empty());
        when(studentRepo.save(newStudent)).thenReturn(newStudent);

        Student saved = studentService.createStudent(newStudent, 1L);

        assertThat(saved.getCourse()).isEqualTo(cs101);
        verify(studentRepo).save(newStudent);
    }

    @Test
    void createStudent_duplicateEmail_throws() {
        Student dup = new Student("Dup", "User", "arjun@example.com", null, null);
        when(courseRepo.findById(1L)).thenReturn(Optional.of(cs101));
        when(studentRepo.findByEmail("arjun@example.com")).thenReturn(Optional.of(arjun));

        assertThatThrownBy(() -> studentService.createStudent(dup, 1L))
                .isInstanceOf(DataIntegrityViolationException.class)
                .hasMessageContaining("arjun@example.com");

        verify(studentRepo, never()).save(any());
    }

    @Test
    void createStudent_courseNotFound_throws() {
        Student s = new Student("X", "Y", "xy@example.com", null, null);
        when(courseRepo.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> studentService.createStudent(s, 99L))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // ── getStudentsWithCourseDetails ──────────────────────────────────────────

    @Test
    void getStudentsWithCourseDetails_delegatesToRepository() {
        StudentCourseDTO dto = new StudentCourseDTO("Arjun Sharma", "arjun@example.com",
                                                     "Data Structures", "CS101", 4);
        when(studentRepo.findAllStudentsWithCourseDetails()).thenReturn(List.of(dto));

        List<StudentCourseDTO> result = studentService.getStudentsWithCourseDetails();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getStudentName()).isEqualTo("Arjun Sharma");
    }

    // ── updateStudent ─────────────────────────────────────────────────────────

    @Test
    void updateStudent_success() {
        Student updated = new Student("Arjun", "Kumar", "arjun@example.com",
                                      LocalDate.of(2002, 3, 15), null);
        when(studentRepo.findById(1L)).thenReturn(Optional.of(arjun));
        when(studentRepo.findByEmail("arjun@example.com")).thenReturn(Optional.of(arjun));
        when(courseRepo.findById(1L)).thenReturn(Optional.of(cs101));
        when(studentRepo.save(arjun)).thenReturn(arjun);

        Student result = studentService.updateStudent(1L, updated, 1L);

        assertThat(result.getLastName()).isEqualTo("Kumar");
    }
}
