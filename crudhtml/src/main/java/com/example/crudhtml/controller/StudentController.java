package com.example.crudhtml.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.crudhtml.entity.Student;
import com.example.crudhtml.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    // Show form
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("list", service.getAll());
        return "index";
    }

    // SAVE / UPDATE
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student) {
        service.save(student);
        return "redirect:/";
    }

    // EDIT
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable int id, Model model) {
        model.addAttribute("student", service.getById(id));
        model.addAttribute("list", service.getAll());
        return "index";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        service.delete(id);
        return "redirect:/";
    }
}
