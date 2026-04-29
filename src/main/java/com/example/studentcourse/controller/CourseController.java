package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // ── List ──────────────────────────────────────────────────────────────────

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "courses/list";
    }

    // ── Create ────────────────────────────────────────────────────────────────

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("course", new Course());
        return "courses/form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("course") Course course,
                       BindingResult result,
                       RedirectAttributes ra,
                       Model model) {
        if (result.hasErrors()) {
            return "courses/form";
        }
        try {
            courseService.createCourse(course);
            ra.addFlashAttribute("successMsg", "Course created successfully!");
            return "redirect:/courses";
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            return "courses/form";
        }
    }

    // ── Update ────────────────────────────────────────────────────────────────

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        return "courses/form";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("course") Course course,
                         BindingResult result,
                         RedirectAttributes ra,
                         Model model) {
        if (result.hasErrors()) {
            return "courses/form";
        }
        try {
            courseService.updateCourse(id, course);
            ra.addFlashAttribute("successMsg", "Course updated successfully!");
            return "redirect:/courses";
        } catch (DataIntegrityViolationException ex) {
            model.addAttribute("errorMsg", ex.getMessage());
            return "courses/form";
        }
    }
}
