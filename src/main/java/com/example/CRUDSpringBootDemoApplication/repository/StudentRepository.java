package com.example.CRUDSpringBootDemoApplication.repository;

import com.example.CRUDSpringBootDemoApplication.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {
    public Student saveStudent(Student student){

        System.out.println("Inside Student Repository");
        // Interact with DB

        // Sending dummy student
        Student s1 = new Student();
        s1.setName("Albab");
        s1.setAge(28);
        s1.setEmail("albab@gmail.com");
        s1.setRollNo(9);
        s1.setSubject("Spring Framework");

        System.out.println("Student s1 created !");
        System.out.println("Exiting Student Repository");
        return s1;
    }
}
