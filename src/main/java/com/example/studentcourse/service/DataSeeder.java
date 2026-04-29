package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final CourseRepository  courseRepo;
    private final StudentRepository studentRepo;

    public DataSeeder(CourseRepository courseRepo, StudentRepository studentRepo) {
        this.courseRepo  = courseRepo;
        this.studentRepo = studentRepo;
    }

    @Override
    public void run(String... args) {
        if (courseRepo.count() > 0) return; // already seeded

        // ── 10 Courses ────────────────────────────────────────────────────────
        List<Course> courses = courseRepo.saveAll(List.of(
            new Course("Data Structures",          "CS101", 4, "Fundamental data structures and algorithms"),
            new Course("Database Systems",         "CS102", 3, "Relational databases, SQL, and transactions"),
            new Course("Operating Systems",        "CS201", 4, "Process management, memory, and file systems"),
            new Course("Computer Networks",        "CS202", 3, "Protocols, TCP/IP stack, and network security"),
            new Course("Software Engineering",     "CS301", 3, "SDLC methodologies, design patterns, testing"),
            new Course("Artificial Intelligence",  "CS302", 4, "Search, knowledge representation, ML basics"),
            new Course("Web Technologies",         "CS401", 3, "HTML, CSS, JavaScript, REST APIs, Spring Boot"),
            new Course("Cloud Computing",          "CS402", 3, "AWS, Azure, containers, and microservices"),
            new Course("Cybersecurity",            "CS501", 3, "Cryptography, threats, and secure design"),
            new Course("Machine Learning",         "CS502", 4, "Supervised, unsupervised learning, deep learning")
        ));

        // ── 10 Students ───────────────────────────────────────────────────────
        studentRepo.saveAll(List.of(
            new Student("Arjun",   "Sharma",     "arjun.sharma@example.com",    LocalDate.of(2002,  3, 15), courses.get(0)),
            new Student("Priya",   "Reddy",      "priya.reddy@example.com",     LocalDate.of(2001, 11,  2), courses.get(1)),
            new Student("Rahul",   "Gupta",      "rahul.gupta@example.com",     LocalDate.of(2003,  6, 20), courses.get(2)),
            new Student("Sneha",   "Patel",      "sneha.patel@example.com",     LocalDate.of(2002,  8, 10), courses.get(3)),
            new Student("Vikram",  "Kumar",      "vikram.kumar@example.com",    LocalDate.of(2001,  1, 25), courses.get(4)),
            new Student("Divya",   "Nair",       "divya.nair@example.com",      LocalDate.of(2003,  4,  7), courses.get(5)),
            new Student("Karthik", "Iyer",       "karthik.iyer@example.com",    LocalDate.of(2002,  9, 18), courses.get(6)),
            new Student("Anu",     "Menon",      "anu.menon@example.com",       LocalDate.of(2001, 12, 30), courses.get(7)),
            new Student("Suresh",  "Rao",        "suresh.rao@example.com",      LocalDate.of(2003,  2, 14), courses.get(8)),
            new Student("Lakshmi", "Venkatesh",  "lakshmi.v@example.com",       LocalDate.of(2002,  7,  5), courses.get(9))
        ));
    }
}
