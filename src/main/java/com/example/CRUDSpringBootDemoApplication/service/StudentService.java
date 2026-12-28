package com.example.CRUDSpringBootDemoApplication.service;

import com.example.CRUDSpringBootDemoApplication.dto.CreateStudentRequestDto;
import com.example.CRUDSpringBootDemoApplication.dto.CreateStudentResponseDto;
import com.example.CRUDSpringBootDemoApplication.dto.UpdateStudentRequestDto;
import com.example.CRUDSpringBootDemoApplication.dto.UpdateStudentResponseDto;
import com.example.CRUDSpringBootDemoApplication.entity.Student;
import com.example.CRUDSpringBootDemoApplication.exception.DuplicateResourceException;
import com.example.CRUDSpringBootDemoApplication.exception.ResourceNotFoundException;
import com.example.CRUDSpringBootDemoApplication.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }
    public CreateStudentResponseDto createStudent(CreateStudentRequestDto createStudentRequestDto){
        Student student = mapToEntity(createStudentRequestDto);
        if(emailExists(student)){
            throw new DuplicateResourceException("Student with email "+ student.getEmail()+ " already exists.");
        }
        Student studentResp = studentRepository.save(student);

        return mapToDto(studentResp);
    }
    public CreateStudentResponseDto getStudent(Long id){
//        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);
//        if(studentResp.isPresent()){
//            return mapToDto(studentResp.get());
//        }
//        return null;

        Student studentResp = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Student with id "+id+" not found"));
        return mapToDto(studentResp);
    }

    public List<CreateStudentResponseDto> getAllStudents(){
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        List<CreateStudentResponseDto> studentResponseDtos = new ArrayList<>();
        for (Student s : studentList)
            studentResponseDtos.add(mapToDto(s));
        return studentResponseDtos;
    }
    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto student){
//        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        Student existingStudent = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Student with id "+id+" not found"));
//        if(existingStudent.isEmpty()){
//            return null;
//        }
//        Student studentToSave = existingStudent.get();
        existingStudent.setName(student.getName());
        existingStudent.setSubject(student.getSubject());
        existingStudent.setRollNo(student.getRollNo());
        existingStudent.setAge(student.getAge());
        existingStudent.setDeleted(false);
        existingStudent.setUpdatedAt(LocalDateTime.now());

        studentRepository.save(existingStudent);

        UpdateStudentResponseDto savedStudent = mapToUpdateResponseDto(existingStudent);

        return savedStudent;
    }
    public void deleteStudent(Long id){
//        Boolean isStudent = studentRepository.existsById(id);
//
//        if(!isStudent) return false;
//
//        studentRepository.deleteById(id);
//        return true;
        Student studentToBeDeleted = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Student with id "+id+" not found"));
        studentRepository.delete(studentToBeDeleted);
    }
    public void deleteStudentSoftly(Long id){
//        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
//        if(existingStudent.isEmpty()){
//            return null;
//        }
//        Student studentToSave = existingStudent.get();
        Student studentToBeDeleted = studentRepository
                .findByIdAndDeletedIsFalse(id)
                .orElseThrow(()->
                        new ResourceNotFoundException("Student with id "+id+" not found"));
        studentToBeDeleted.setDeleted(true);
        studentRepository.save(studentToBeDeleted);
//        return true;
    }

    private Student mapToEntity(CreateStudentRequestDto studentRequestDto){
        Student student = new Student();
        student.setName(studentRequestDto.getName());
        student.setAge(studentRequestDto.getAge());
        student.setEmail(studentRequestDto.getEmail());
        student.setRollNo(studentRequestDto.getRollNo());
        student.setSubject(studentRequestDto.getSubject());
        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());
        student.setDeleted(false);

        return student;
    }

    private CreateStudentResponseDto mapToDto(Student student){
        CreateStudentResponseDto studentResponse = new CreateStudentResponseDto();
        studentResponse.setName(student.getName());
        studentResponse.setAge(student.getAge());
        studentResponse.setEmail(student.getEmail());
        studentResponse.setRollNo(student.getRollNo());
        studentResponse.setSubject(student.getSubject());
        studentResponse.setId(student.getId());
        studentResponse.setCreatedAt(student.getCreatedAt());
        studentResponse.setUpdatedAt(student.getUpdatedAt());

        return studentResponse;
    }
    private UpdateStudentResponseDto mapToUpdateResponseDto(Student student){
        UpdateStudentResponseDto savedStudent = new UpdateStudentResponseDto();
        savedStudent.setName(student.getName());
        savedStudent.setAge(student.getAge());
        savedStudent.setEmail(student.getEmail());
        savedStudent.setRollNo(student.getRollNo());
        savedStudent.setSubject(student.getSubject());
        savedStudent.setId(student.getId());
        savedStudent.setUpdatedAt(student.getUpdatedAt());

        return savedStudent;
    }
    private Boolean emailExists(Student student){
        return studentRepository.existsByEmail(student.getEmail());
    }
}
