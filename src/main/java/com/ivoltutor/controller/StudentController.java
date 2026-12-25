package com.ivoltutor.controller;

import com.ivoltutor.model.Student;
import com.ivoltutor.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService studentService) {
        this.service = studentService;
    }

    @GetMapping("/api/students")
    public List<Student> getStudents() {
        return service.getAllStudents();
    }
}