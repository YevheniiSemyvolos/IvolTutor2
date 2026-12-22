package com.ivoltutor.service;

import com.ivoltutor.repository.StudentRepository;
import com.ivoltutor.model.Student;

import java.math.BigDecimal;
import java.util.List;


public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public boolean addStudent(Student student) {
        if (repository.findById(student.getId()) == null) {
            repository.save(student);
            return true;
        }
        return false;
    }

    public Student getStudentById(int id) {
        return repository.findById(id);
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
        if (student != null && student.isActive()) {
            student.setActive(false);
            return true;
        }
        return false;
    }

    public boolean activateStudent(int id) {
        Student student = repository.findById(id);
        if (student != null && !student.isActive()) {
            student.setActive(true);
            return true;
        }
        return false;
    }

    public boolean updateHourlyRate(int id, BigDecimal hourlyRate) {
        if  (hourlyRate != null && hourlyRate.compareTo(BigDecimal.ZERO) > 0) {
            Student student = repository.findById(id);
            if (student != null) {
                student.setHourlyRate(hourlyRate);
                return true;
            }
        }
        return false;
    }
}