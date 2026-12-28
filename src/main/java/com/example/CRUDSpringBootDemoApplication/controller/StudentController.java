package com.example.CRUDSpringBootDemoApplication.controller;

import com.example.CRUDSpringBootDemoApplication.dto.CreateStudentRequestDto;
import com.example.CRUDSpringBootDemoApplication.dto.CreateStudentResponseDto;
import com.example.CRUDSpringBootDemoApplication.dto.UpdateStudentRequestDto;
import com.example.CRUDSpringBootDemoApplication.dto.UpdateStudentResponseDto;
import com.example.CRUDSpringBootDemoApplication.entity.Student;
import com.example.CRUDSpringBootDemoApplication.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    // create Student
    @PostMapping("/create")
    public ResponseEntity<CreateStudentResponseDto> createStudent
    (@Valid @RequestBody CreateStudentRequestDto studentReq){

        CreateStudentResponseDto createdStudent = studentService.createStudent(studentReq);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    // read one Student
    @GetMapping("/get")
    public ResponseEntity<CreateStudentResponseDto> getStudent(@RequestParam Long id){
        CreateStudentResponseDto studentResponse = studentService.getStudent(id);

//        if(studentResponse == null){
//            return ResponseEntity
//                    .status(HttpStatus.NOT_FOUND)
//                    .body(null);
//        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentResponse);
    }
    @GetMapping("/getAll")
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudent(){
        List<CreateStudentResponseDto> studentList = studentService.getAllStudents();

//        if(studentList.isEmpty()){
//            return ResponseEntity
//                    .status(HttpStatus.NOT_FOUND)
//                    .body(null);
//        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentList);
    }

    // update Student
    @PutMapping("/update/{id}")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@PathVariable Long id,
                                                 @RequestBody UpdateStudentRequestDto studentReq){
        UpdateStudentResponseDto studentResponse = studentService.updateStudent(id,studentReq);

//        if(studentResponse == null){
//            return ResponseEntity
//                    .status(HttpStatus.NOT_FOUND)
//                    .body(null);
//        }
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentResponse);
    }

    // delete Student
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
//        Boolean isDeleted = studentService.deleteStudent(id);
        studentService.deleteStudent(id);
//        if(!isDeleted){
//            return ResponseEntity.notFound().build();
//        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteSoftlyById(@PathVariable Long id){
//        Boolean isDeleted = studentService.deleteStudentSoftly(id);
//
//        if(!isDeleted){
//            return ResponseEntity.notFound().build();
//        }
        studentService.deleteStudentSoftly(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
