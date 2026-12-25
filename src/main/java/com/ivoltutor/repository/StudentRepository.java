package com.ivoltutor.repository;
import com.ivoltutor.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class StudentRepository {
    private final Map<Integer, Student> students;

    public StudentRepository() {
        this.students = new HashMap<>();
    }

    public void save(Student newStudent) {
        students.putIfAbsent(newStudent.getId(), newStudent);
    }

    public List<Student> findAll() {
        return new ArrayList<>(students.values());
    }

    public Student findById(int id) {
        return this.students.get(id);
    }

    public boolean deleteById(int id) {
        return students.remove(id) != null;
    }

    public int count() {
        return students.size();
    }
}