package com.ivoltutor.repository;
import com.ivoltutor.model.Student;

import java.util.List;

public class StudentRepository {
    private final List<Student> students;

    public StudentRepository(List<Student> students) {
        this.students = students;
    }

    public void save(Student newStudent) {
        if  (!this.students.contains(newStudent)) {
            for (Student student : this.students) {
                if  (student.getId() == newStudent.getId()) {
                    return;
                }
            }
            students.add(newStudent);
        }
    }

    public List<Student> findAll() {
        return List.copyOf(students);
    }

    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean deleteById(int id) {
        return this.students.removeIf(student -> student.getId() == id);
    }

    public int count() {
        return students.size();
    }


}