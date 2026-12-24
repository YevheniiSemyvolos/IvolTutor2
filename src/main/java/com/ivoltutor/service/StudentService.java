package com.ivoltutor.service;

import com.ivoltutor.exception.DuplicateStudentException;
import com.ivoltutor.exception.StudentNotFoundException;
import com.ivoltutor.repository.StudentRepository;
import com.ivoltutor.model.Student;

import java.math.BigDecimal;
import java.util.List;


public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(Student student) {
        if (student == null) {
            throw new StudentNotFoundException("Student cannot be null");
        }
        if (repository.findById(student.getId()) != null) {
            throw new DuplicateStudentException("Student with id " + student.getId() + " already exists");
        }
        repository.save(student);
    }

    public Student getStudentById(int id) {
        Student student = repository.findById(id);
        if (student == null) {
            throw new StudentNotFoundException("Student with id " + id + " not found");
        }
        return student;
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public List<Student> getActiveStudents() {
        List<Student> students = repository.findAll();
        students.removeIf(student ->  !student.isActive());
        return students;
    }

    public boolean deactivateStudent(int id) {
        Student student = repository.findById(id);
        if (student == null) {
            throw new StudentNotFoundException("Student with id " + id + " not found");
        }
        if (student.isActive()) {
            student.setActive(false);
            return true;
        }
        return false;
    }

    public boolean activateStudent(int id) {
        Student student = repository.findById(id);
        if (student == null) {
            throw new StudentNotFoundException("Student with id " + id + " not found");
        }
        if (!student.isActive()) {
            student.setActive(true);
            return true;
        }
        return false;
    }

    public void updateHourlyRate(int id, BigDecimal hourlyRate) {
        Student student = repository.findById(id);
        if  (student == null) {
            throw new StudentNotFoundException("Student with id " + id + " not found");
        }
        student.setHourlyRate(hourlyRate);
    }
}