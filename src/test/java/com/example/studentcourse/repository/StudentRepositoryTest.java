package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.entity.StudentCourseDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Uses @DataJpaTest which spins up an embedded H2 database automatically.
 * No MySQL required for tests.
 */
@DataJpaTest
class StudentRepositoryTest {

    @Autowired TestEntityManager em;
    @Autowired StudentRepository studentRepo;

    private Course persistCourse(String name, String code) {
        return em.persistAndFlush(new Course(name, code, 3, "desc"));
    }

    private Student persistStudent(String first, String last, String email, Course c) {
        return em.persistAndFlush(new Student(first, last, email,
                LocalDate.of(2002, 1, 1), c));
    }

    @Test
    void findByEmail_found() {
        Course c = persistCourse("CS101", "DSA");
        persistStudent("Arjun", "Sharma", "arjun@test.com", c);

        Optional<Student> result = studentRepo.findByEmail("arjun@test.com");

        assertThat(result).isPresent();
        assertThat(result.get().getFirstName()).isEqualTo("Arjun");
    }

    @Test
    void findByEmail_notFound() {
        Optional<Student> result = studentRepo.findByEmail("nobody@test.com");
        assertThat(result).isEmpty();
    }

    @Test
    void findAllStudentsWithCourseDetails_innerJoin() {
        Course c1 = persistCourse("Data Structures", "CS101");
        Course c2 = persistCourse("Machine Learning", "CS502");
        persistStudent("Priya", "Reddy",  "priya@test.com",  c1);
        persistStudent("Rahul", "Gupta",  "rahul@test.com",  c2);

        List<StudentCourseDTO> dtos = studentRepo.findAllStudentsWithCourseDetails();

        assertThat(dtos).hasSize(2);
        assertThat(dtos).anyMatch(d -> d.getStudentName().contains("Priya")
                                    && d.getCourseCode().equals("CS101"));
    }

    @Test
    void findByCourseId_returnsStudentsInCourse() {
        Course c = persistCourse("Web Tech", "CS401");
        persistStudent("A", "B", "ab@test.com", c);
        persistStudent("C", "D", "cd@test.com", c);

        List<Student> students = studentRepo.findByCourseId(c.getId());

        assertThat(students).hasSize(2);
    }
}
