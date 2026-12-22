package com.example.CRUDSpringBootDemoApplication.service;

import com.example.CRUDSpringBootDemoApplication.dto.CreateStudentRequestDto;
import com.example.CRUDSpringBootDemoApplication.dto.CreateStudentResponseDto;
import com.example.CRUDSpringBootDemoApplication.dto.UpdateStudentRequestDto;
import com.example.CRUDSpringBootDemoApplication.dto.UpdateStudentResponseDto;
import com.example.CRUDSpringBootDemoApplication.entity.Student;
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

        Student studentResp = studentRepository.save(student);

        return mapToDto(studentResp);
    }
    public CreateStudentResponseDto getStudent(Long id){
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);
        if(studentResp.isPresent()){
            return mapToDto(studentResp.get());
        }
        return null;
    }

    public List<CreateStudentResponseDto> getAllStudents(){
        List<Student> studentList = studentRepository.findByDeletedIsFalse();
        List<CreateStudentResponseDto> studentResponseDtos = new ArrayList<>();
        for (Student s : studentList)
            studentResponseDtos.add(mapToDto(s));
        return studentResponseDtos;
    }
    public UpdateStudentResponseDto updateStudent(Long id, UpdateStudentRequestDto student){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingStudent.isEmpty()){
            return null;
        }
        Student studentToSave = existingStudent.get();
        studentToSave.setName(student.getName());
        studentToSave.setSubject(student.getSubject());
        studentToSave.setRollNo(student.getRollNo());
        studentToSave.setAge(student.getAge());
        studentToSave.setDeleted(false);
        studentToSave.setUpdatedAt(LocalDateTime.now());

        studentRepository.save(studentToSave);

        UpdateStudentResponseDto savedStudent = mapToUpdateResponseDto(studentToSave);

        return savedStudent;
    }
    public Boolean deleteStudent(Long id){
        Boolean isStudent = studentRepository.existsById(id);

        if(!isStudent) return false;

        studentRepository.deleteById(id);
        return true;
    }
    public Boolean deleteStudentSoftly(Long id){
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if(existingStudent.isEmpty()){
            return null;
        }
        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);
        return true;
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
}
