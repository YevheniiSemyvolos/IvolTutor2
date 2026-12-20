package com.ivoltutor;
import com.ivoltutor.model.Student;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Student student1 = new Student(1, "Ast", "Tesla", "pipa@gmail.com", BigDecimal.valueOf(20));
        Student student2 = new Student(2, "Yarik", "Shapa", "yarik@gmail.com", BigDecimal.valueOf(15));

        //Data before change
        System.out.println("Student 1: " + student1.getFullName());
        System.out.println("Lesson Cost: " + student1.getHourlyRate());
        System.out.println();

        System.out.println("Student 2: " + student2.getFullName());
        System.out.println("Lesson Cost: " + student2.getHourlyRate());
        System.out.println();

        System.out.println("-----------------------------------------------");

        //changing hourly rate and active
        student1.setHourlyRate(BigDecimal.valueOf(100));
        student2.setActive(false);

        //Data after change
        System.out.println("Student 1: " + student1.getFullName());
        System.out.println("Lesson Cost: " + student1.getHourlyRate());

        System.out.println();

        System.out.println("Student 2: " + student2.getFullName());
        System.out.println("Lesson Cost: " + student2.getHourlyRate());
    }
}