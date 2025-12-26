package com.andrei.data_service.controller;

import com.andrei.data_service.entity.Student;
import com.andrei.data_service.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class StudentController implements com.andrei.data_service.api.StudentsApi {

    private final StudentRepository studentRepository;

    @Override
    public ResponseEntity<com.andrei.data_service.model.StudentResponse> createStudent(
            com.andrei.data_service.model.StudentCreateRequest studentCreateRequest) {

        Student student = new Student();
        student.setFullName(studentCreateRequest.getFullName());
        student.setPassport(studentCreateRequest.getPassport());

        Student savedStudent = studentRepository.save(student);

        com.andrei.data_service.model.StudentResponse response =
                new com.andrei.data_service.model.StudentResponse();
        response.setId(savedStudent.getId());
        response.setFullName(savedStudent.getFullName());
        response.setPassport(savedStudent.getPassport());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<com.andrei.data_service.model.StudentResponse> getStudentById(Long studentId) {
        return studentRepository.findById(studentId)
                .map(student -> {
                    com.andrei.data_service.model.StudentResponse response =
                            new com.andrei.data_service.model.StudentResponse();
                    response.setId(student.getId());
                    response.setFullName(student.getFullName());
                    response.setPassport(student.getPassport());
                    return ResponseEntity.ok(response);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}