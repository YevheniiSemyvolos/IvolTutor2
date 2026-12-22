package com.ivoltutor.repository;
import com.ivoltutor.model.Student;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
        if  (this.students.containsKey(id)) {
            this.students.remove(id);
            return true;
        }
        return false;
    }

    public int count() {
        return students.size();
    }


}