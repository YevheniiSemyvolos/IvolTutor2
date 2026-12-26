package com.ivoltutor.controller;

import com.ivoltutor.dto.CreateStudentRequest;
import com.ivoltutor.dto.UpdateHourlyRateRequest;
import com.ivoltutor.model.Student;
import com.ivoltutor.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.net.URI;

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

    @PostMapping
    public ResponseEntity<Void> addStudent(
            @RequestBody CreateStudentRequest request
    ) {
        Student student = new Student(
                request.id(),
                request.firstName(),
                request.lastName(),
                request.email(),
                request.hourlyRate()
        );
        this.service.addStudent(student);

        return ResponseEntity
                .created(URI.create("/api/students/" + student.getId()))
                .build();
    }

    @GetMapping("/active")
    public List<Student> getActiveStudents() {
        return this.service.getActiveStudents();
    }

    @PatchMapping("/{id}/hourly-rate")
    public ResponseEntity<Void> updateHourlyRate(
            @PathVariable int id, @RequestBody UpdateHourlyRateRequest request
    ) {
        this.service.updateHourlyRate(id, request.hourlyRate());
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/activate")
    public ResponseEntity<Void> activateStudent(@PathVariable int id) {
        this.service.activateStudent(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/deactivate")
    public ResponseEntity<Void> deactivateStudent(@PathVariable int id) {
        this.service.deactivateStudent(id);
        return ResponseEntity.noContent().build();
    }
}