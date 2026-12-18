package com.example.CRUDSpringBootDemoApplication.service;

import com.example.CRUDSpringBootDemoApplication.entity.Student;
import com.example.CRUDSpringBootDemoApplication.repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    public StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }
    public Student createStudent(Student student){
        System.out.println("Inside Student Service");
        Student studentResp = studentRepository.saveStudent(student);
        System.out.println("Exiting Student Service");
        return studentResp;
    }
}
