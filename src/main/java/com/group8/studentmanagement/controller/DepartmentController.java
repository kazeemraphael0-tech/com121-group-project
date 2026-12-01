package com.group8.studentmanagement.controller;

import com.group8.studentmanagement.model.Department;
import com.group8.studentmanagement.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/departments")
public class DepartmentController {
    private final DepartmentService service;
    public DepartmentController(DepartmentService service) { this.service = service; }

    @GetMapping
    public String list(@RequestParam(required = false) String q, Model model) {
        model.addAttribute("departments", service.search(q));
        model.addAttribute("q", q == null ? "" : q);
        return "departments/list";
    }

    @GetMapping("/new")
    public String create(Model model) {
        model.addAttribute("department", new Department());
        model.addAttribute("pageTitle", "Add department");
        return "departments/form";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Integer id, Model model) {
        model.addAttribute("department", service.get(id));
        model.addAttribute("pageTitle", "Edit department");
        return "departments/form";
    }

    @PostMapping
    public String save(@ModelAttribute Department department, RedirectAttributes flash) {
        try {
            service.save(department);
            flash.addFlashAttribute("successMessage", "Department saved successfully.");
            return "redirect:/departments";
        } catch (IllegalArgumentException ex) {
            flash.addFlashAttribute("errorMessage", ex.getMessage());
            return department.getDepartmentId() == null ? "redirect:/departments/new"
                    : "redirect:/departments/" + department.getDepartmentId() + "/edit";
        }
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Integer id, RedirectAttributes flash) {
        try {
            service.delete(id);
            flash.addFlashAttribute("successMessage", "Department deleted.");
        } catch (IllegalArgumentException ex) {
            flash.addFlashAttribute("errorMessage", ex.getMessage());
        }
        return "redirect:/departments";
    }
}
