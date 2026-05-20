package com.example.studentservice.controller;

import com.example.studentservice.entity.Student;
import com.example.studentservice.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentViewController {

    @Autowired
    private StudentRepository repository;

    // OPEN FORM
    @GetMapping("/")
    public String openForm(Model model) {

        model.addAttribute("student", new Student());

        return "student-form";
    }

    // SAVE STUDENT
    @PostMapping("/saveStudent")
    public String saveStudent(
            @ModelAttribute Student student,
            Model model) {

        repository.save(student);

        model.addAttribute("message",
                "Student Registered Successfully");

        return "success";
    }
}