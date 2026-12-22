package com.ivoltutor;
import com.ivoltutor.model.Student;
import com.ivoltutor.repository.StudentRepository;
import com.ivoltutor.service.StudentService;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        StudentRepository repository = new StudentRepository();
        StudentService service = new StudentService(repository);

        //test 1
        System.out.println("TEST 1:");
        Student student1 = new Student(1, "Ast", "Tesla", "pipa@gmail.com", BigDecimal.valueOf(20));
        Student student2 = new Student(2, "Yarik", "Shapa", "yarik@gmail.com", BigDecimal.valueOf(15));

        service.addStudent(student1);
        service.addStudent(student2);

        System.out.println(service.getAllStudents().size());                     //expected: 2

        //test 2
        System.out.println("TEST 2:");
        for (Student student : service.getAllStudents()) {
            System.out.println(student.getFullName());              //expected: Ast Tesla Yarik Shapa
        }

        //test 3
        System.out.println("TEST 3:");
        System.out.println(service.findById(1).getFullName());   //exected: Ast Tesla

        //test 4
        System.out.println("TEST 4:");
        System.out.println(repository.findById(999));               //exected: null

        //test 5
        System.out.println("TEST 5:");
        repository.save(student1);
        System.out.println(repository.count());                     //exected: 2

        //test 6
        System.out.println("TEST 6:");
        Student student3 = new Student(1, "Vlad", "Musia", "musik@gmail.com", BigDecimal.valueOf(40));
        repository.save(student3);
        System.out.println(repository.count());                     //exected: 2

        //test 7
        System.out.println("TEST 7:");
        System.out.println(repository.deleteById(2));               //exected: true

        //test 8
        System.out.println("TEST 8:");
        System.out.println(repository.count());                     //expected: 1

        //test 9
        System.out.println("TEST 9:");
        System.out.println(repository.deleteById(999));             //expected: false

        //test 10
        System.out.println("TEST 10:");
        System.out.println(repository.findById(2));                 //expected: null

    }
}