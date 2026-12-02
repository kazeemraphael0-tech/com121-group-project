package com.group8.studentmanagement.controller;

import com.group8.studentmanagement.model.Course;
import com.group8.studentmanagement.model.Department;
import com.group8.studentmanagement.repository.DepartmentRepository;
import com.group8.studentmanagement.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courses")
public class CourseController {
    private final CourseService service;
    private final DepartmentRepository departments;
    public CourseController(CourseService service, DepartmentRepository departments) {
        this.service = service; this.departments = departments;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("courses", service.search(q));
        model.addAttribute("departments", departments.findAll());
        model.addAttribute("q", q == null ? "" : q);
        java.util.Map<Integer, String> names = new java.util.HashMap<>();
        for (Department d : departments.findAll()) names.put(d.getDepartmentId(), d.getDepartmentName());
        model.addAttribute("departmentNames", names);
        return "courses/list";
    }

    @GetMapping("/new")
    public String create(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("departments", departments.findAll());
        model.addAttribute("pageTitle", "Add course");
        return "courses/form";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("course", service.get(id));
        model.addAttribute("departments", departments.findAll());
        model.addAttribute("pageTitle", "Edit course");
        return "courses/form";
    }

    @PostMapping
    public String save(@ModelAttribute Course course, RedirectAttributes flash) {
        try {
            service.save(course);
            flash.addFlashAttribute("successMessage", "Course saved successfully.");
            return "redirect:/courses";
        } catch (IllegalArgumentException ex) {
            flash.addFlashAttribute("errorMessage", ex.getMessage());
            return course.getCourseId() == null ? "redirect:/courses/new"
                    : "redirect:/courses/" + course.getCourseId() + "/edit";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, RedirectAttributes flash) {
        try {
            service.delete(id);
            flash.addFlashAttribute("successMessage", "Course deleted.");
        } catch (IllegalArgumentException ex) {
            flash.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/courses";
    }
}
