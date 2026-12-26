package com.ivoltutor.controller;

import com.ivoltutor.model.Student;
import com.ivoltutor.service.StudentService;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Book;
import java.math.BigDecimal;
import java.util.List;

@RequestMapping("/api/students")
@RestController
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService studentService) {
        this.service = studentService;
    }

    @GetMapping
    public List<Student> getStudents() {
        return this.service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable int id) {
        return this.service.getStudentById(id);
    }

    public record CreateStudentRequest(
            int id,
            String firstName,
            String lastName,
            String email,
            BigDecimal hourlyRate
    ) {}

    @PostMapping
    public ResponseEntity<Student> addStudent(@RequestBody CreateStudentRequest request) {
        Student student = new Student(
                request.id(),
                request.firstName(),
                request.lastName(),
                request.email(),
                request.hourlyRate()
        );
        this.service.addStudent(student);

        return ResponseEntity.status(HttpStatusCode.valueOf(201)).build();
    }
}