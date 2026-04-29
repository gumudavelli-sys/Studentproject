package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.entity.StudentCourseDTO;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository  courseRepository;

    public StudentService(StudentRepository studentRepository,
                          CourseRepository  courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository  = courseRepository;
    }

    // ── Read ──────────────────────────────────────────────────────────────────

    @Transactional(readOnly = true)
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + id));
    }

    /** Inner-join projection used in the combined report view. */
    @Transactional(readOnly = true)
    public List<StudentCourseDTO> getStudentsWithCourseDetails() {
        return studentRepository.findAllStudentsWithCourseDetails();
    }

    // ── Create ────────────────────────────────────────────────────────────────

    public Student createStudent(Student student, Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + courseId));

        // Guard: duplicate email
        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new DataIntegrityViolationException(
                    "A student with email '" + student.getEmail() + "' already exists.");
        }

        student.setCourse(course);
        return studentRepository.save(student);
    }

    // ── Update ────────────────────────────────────────────────────────────────

    public Student updateStudent(Long id, Student updated, Long courseId) {
        Student existing = getStudentById(id);

        // Duplicate email check (exclude self)
        Optional<Student> byEmail = studentRepository.findByEmail(updated.getEmail());
        if (byEmail.isPresent() && !byEmail.get().getId().equals(id)) {
            throw new DataIntegrityViolationException(
                    "Another student already uses email '" + updated.getEmail() + "'.");
        }

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found: " + courseId));

        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        existing.setDateOfBirth(updated.getDateOfBirth());
        existing.setCourse(course);
        return studentRepository.save(existing);
    }
}
