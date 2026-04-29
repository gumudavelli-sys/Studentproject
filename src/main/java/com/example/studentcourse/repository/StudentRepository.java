package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Student;
import com.example.studentcourse.entity.StudentCourseDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /** Derived query – duplicate email check. */
    Optional<Student> findByEmail(String email);

    /**
     * Custom JPQL inner-join query that returns a flat projection of
     * student + course data joined on the FK relationship.
     */
    @Query("""
            SELECT new com.example.studentcourse.entity.StudentCourseDTO(
                CONCAT(s.firstName, ' ', s.lastName),
                s.email,
                c.name,
                c.courseCode,
                c.credits)
            FROM Student s
            INNER JOIN s.course c
            ORDER BY s.lastName, s.firstName
            """)
    List<StudentCourseDTO> findAllStudentsWithCourseDetails();

    /** Filter students by course id. */
    List<Student> findByCourseId(Long courseId);
}
