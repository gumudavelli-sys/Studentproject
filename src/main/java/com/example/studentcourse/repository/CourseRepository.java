package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    /** Derived query – used to check for duplicate course codes on create/update. */
    Optional<Course> findByCourseCode(String courseCode);

    /** Derived query – check duplicate name. */
    Optional<Course> findByName(String name);
}
