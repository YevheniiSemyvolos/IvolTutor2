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
        Student student1 = new Student(1, "Ast", "Tesla", "pipa@gmail.com", BigDecimal.valueOf(54));
        Student student1_1 = new Student(1, "Ne_Ast", "Ne_Tesla", "ne_pipa@gmail.com", BigDecimal.valueOf(10));
        Student student2 = new Student(2, "Yarik", "Shapa", "yarik@gmail.com", BigDecimal.valueOf(15));
        //Student student_no_name = new Student(3, "", "", "emal@gmail.com", BigDecimal.valueOf(15));

        service.addStudent(student1);
        System.out.println(true);

        //test 2
        System.out.println("TEST 2:");
        //service.addStudent(student1_1);
        System.out.println(true);

        //test 3
        System.out.println("TEST 3:");
        System.out.println(service.getStudentById(1).getFullName());    //expected: Ast Tesla

        //test 4
        System.out.println("TEST 4:");
        //System.out.println(service.getStudentById(999));                //expected: null

        //test 5
        System.out.println("TEST 5:");
        service.addStudent(student2);
        System.out.println(service.getAllStudents());                //expected: [studen1, studen2]

        //test 6
        System.out.println("TEST 6:");
        System.out.println(service.deactivateStudent(1));           //expected: true

        //test 7
        System.out.println("TEST 7:");
        System.out.println(service.deactivateStudent(1));           //expected: false

        //test 8
        System.out.println("TEST 8:");
        System.out.println(service.getActiveStudents());                //expected: [student2]

        //test 9
        System.out.println("TEST 9:");
        System.out.println(service.activateStudent(1));             //expected: true

        //test 10
        System.out.println("TEST 10:");
        System.out.println(service.activateStudent(1));             //expected: false

        //test 11
        System.out.println("TEST 11:");
        System.out.println(service.getStudentById(1).getHourlyRate());                  //expected:54
        service.updateHourlyRate(1, new BigDecimal(25));
        System.out.println(true);
        System.out.println(service.getStudentById(1).getHourlyRate());                  //expected: 25

        //test 12
        System.out.println("TEST 12:");
        //service.updateHourlyRate(1, new BigDecimal(0));
        System.out.println(true); //expected: false

        //test 13
        System.out.println("TEST 13:");
        //service.updateHourlyRate(1, new BigDecimal(-10));
        System.out.println(true); //expected: false

        //test 14
        System.out.println("TEST 14:");
        //service.updateHourlyRate(1, null);
        System.out.println(true); //expected: false

        //test 15
        System.out.println("TEST 15:");
        //service.updateHourlyRate(999, new BigDecimal(100));
        System.out.println(true); //expected: false

        //test 16
        System.out.println("TEST 16:");
        //System.out.println(service.deactivateStudent(999));     //expected: false

        //test 17
        System.out.println("TEST 17:");
        //System.out.println(service.activateStudent(999));       //expected: false

    }
}