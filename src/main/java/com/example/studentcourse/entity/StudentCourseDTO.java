package com.example.studentcourse.entity;

/**
 * DTO produced by the custom JPQL inner-join query.
 */
public class StudentCourseDTO {

    private String studentName;
    private String email;
    private String courseName;
    private String courseCode;
    private Integer credits;

    public StudentCourseDTO(String studentName, String email,
                            String courseName, String courseCode, Integer credits) {
        this.studentName = studentName;
        this.email       = email;
        this.courseName  = courseName;
        this.courseCode  = courseCode;
        this.credits     = credits;
    }

    public String getStudentName() { return studentName; }
    public String getEmail()       { return email; }
    public String getCourseName()  { return courseName; }
    public String getCourseCode()  { return courseCode; }
    public Integer getCredits()    { return credits; }
}
