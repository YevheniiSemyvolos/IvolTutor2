package com.ivoltutor.controller;

import com.ivoltutor.dto.CreateStudentRequest;
import com.ivoltutor.dto.UpdateHourlyRateRequest;
import com.ivoltutor.model.Student;
import com.ivoltutor.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/active")
    public List<Student> getActiveStudents() {
        return this.service.getActiveStudents();
    }

    @PatchMapping("{id}/hourly-rate")
    public ResponseEntity<Void> UpdateHourlyRateOfStudent(
            @PathVariable int id, @RequestBody UpdateHourlyRateRequest request
    ) {
        this.service.updateHourlyRate(id, request.hourlyRate());
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("{id}/activate")
    public ResponseEntity<Void> activateStudent(@PathVariable int id) {
        this.service.activateStudent(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("{id}/deactivate")
    public ResponseEntity<Void> deactivateStudent(@PathVariable int id) {
        this.service.deactivateStudent(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}