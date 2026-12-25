package com.ivoltutor.service;

import com.ivoltutor.exception.DuplicateStudentException;
import com.ivoltutor.exception.StudentNotFoundException;
import com.ivoltutor.model.Student;
import com.ivoltutor.repository.StudentRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {
    @Test
    void shouldAddStudent() {
        StudentService service = createServiceWithOneStudent();

        assertEquals(1, service.getAllStudents().size());
        assertEquals("Ast", service.getStudentById(1).getFirstName());
        assertEquals("Tesla", service.getStudentById(1).getLastName());
        assertEquals("ast@gmail.com", service.getStudentById(1).getEmail());
        assertEquals(BigDecimal.valueOf(54), service.getStudentById(1).getHourlyRate());
    }

    @Test
    void shouldRejectDuplicateStudent() {
        StudentService service = createServiceWithOneStudent();
        Student student_dup =  new Student(
                1, "Zheka", "Semik", "semik@gmail.com", BigDecimal.valueOf(50)
        );

        assertThrows(DuplicateStudentException.class, () -> service.addStudent(student_dup));
    }

    @Test
    void shouldThrowExceptionWhenStudentNotFound() {
        StudentService service = createServiceWithOneStudent();

        assertThrows(StudentNotFoundException.class, () -> service.getStudentById(100));
    }

    @Test
    void shouldDeactivateStudent() {
        StudentService service = createServiceWithOneStudent();

        assertTrue(service.getStudentById(1).isActive());

        service.deactivateStudent(1);
        assertFalse(service.getStudentById(1).isActive());
        assertEquals(1, service.getAllStudents().size());
    }

    @Test
    void shouldUpdateHourlyRate() {
        StudentService service = createServiceWithOneStudent();

        assertEquals(BigDecimal.valueOf(54), service.getStudentById(1).getHourlyRate());
        service.updateHourlyRate(1,BigDecimal.valueOf(99));
        assertEquals(BigDecimal.valueOf(99), service.getStudentById(1).getHourlyRate());
    }

    private StudentService createServiceWithOneStudent() {
        StudentRepository repository = new StudentRepository();
        StudentService service = new StudentService(repository);
        Student student = new Student(
                1, "Ast", "Tesla", "ast@gmail.com", BigDecimal.valueOf(54)
        );
        service.addStudent(student);
        return service;
    }
}