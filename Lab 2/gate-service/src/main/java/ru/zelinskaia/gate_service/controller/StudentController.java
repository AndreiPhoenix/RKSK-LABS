package ru.zelinskaia.gate_service.controller;

import ru.zelinskaia.gate_service.api.StudentsApi;
import ru.zelinskaia.gate_service.client.DataServiceClient;
import ru.zelinskaia.gate_service.model.StudentCreateRequest;
import ru.zelinskaia.gate_service.model.StudentResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class StudentController implements StudentsApi {

    private final DataServiceClient dataServiceClient;

    @Override
    public ResponseEntity<StudentResponse> createStudent(StudentCreateRequest studentCreateRequest) {
        StudentResponse response = dataServiceClient.createStudent(studentCreateRequest);
        return ResponseEntity.status(201).body(response);
    }

    @Override
    public ResponseEntity<StudentResponse> getStudentById(Long studentId) {
        StudentResponse response = dataServiceClient.getStudentById(studentId);
        return ResponseEntity.ok(response);
    }
}