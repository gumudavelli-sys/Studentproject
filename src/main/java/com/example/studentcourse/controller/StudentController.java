package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Student;
import com.example.studentcourse.service.CourseService;
import com.example.studentcourse.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService  courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService  = courseService;
    }

    // ── List ──────────────────────────────────────────────────────────────────

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "students/list";
    }

    /** Combined inner-join view */
    @GetMapping("/report")
    public String report(Model model) {
        model.addAttribute("rows", studentService.getStudentsWithCourseDetails());
        return "students/report";
    }

    // ── Create ────────────────────────────────────────────────────────────────

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("courses", courseService.getAllCourses());
        return "students/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("student") Student student,
                       BindingResult result,
                       @RequestParam("courseId") Long courseId,
                       RedirectAttributes ra,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("courses", courseService.getAllCourses());
            model.addAttribute("selectedCourseId", courseId);
            return "students/form";
        }
        try {
            studentService.createStudent(student, courseId);
            ra.addFlashAttribute("successMsg", "Student enrolled successfully!");
            return "redirect:/students";
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("courses", courseService.getAllCourses());
            model.addAttribute("selectedCourseId", courseId);
            return "students/form";
        }
    }

    // ── Update ────────────────────────────────────────────────────────────────

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Student student = studentService.getStudentById(id);
        model.addAttribute("student", student);
        model.addAttribute("courses", courseService.getAllCourses());
        model.addAttribute("selectedCourseId", student.getCourse().getId());
        return "students/form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("student") Student student,
                         BindingResult result,
                         @RequestParam("courseId") Long courseId,
                         RedirectAttributes ra,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("courses", courseService.getAllCourses());
            model.addAttribute("selectedCourseId", courseId);
            return "students/form";
        }
        try {
            studentService.updateStudent(id, student, courseId);
            ra.addFlashAttribute("successMsg", "Student updated successfully!");
            return "redirect:/students";
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            model.addAttribute("courses", courseService.getAllCourses());
            model.addAttribute("selectedCourseId", courseId);
            return "students/form";
        }
    }
}
