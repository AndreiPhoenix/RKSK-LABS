package com.andrei.data_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.andrei.data_service.api.StudentsApi;  // Импортируем СГЕНЕРИРОВАННЫЙ интерфейс!
import com.andrei.data_service.model.StudentDataCreateRequest;
import com.andrei.data_service.model.StudentDataResponse;
import com.andrei.data_service.entity.Student;
import com.andrei.data_service.repository.StudentRepository;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class StudentController implements StudentsApi {  // Реализуем СГЕНЕРИРОВАННЫЙ интерфейс!

    private final StudentRepository studentRepository;

    @Override
    public ResponseEntity<StudentDataResponse> createStudentDataInData(StudentDataCreateRequest request) {
        // Создаем сущность Student из запроса
        Student student = new Student();
        student.setName(request.getFullName());
        student.setPassport(request.getPassport());

        // Сохраняем в БД
        Student savedStudent = studentRepository.save(student);

        // Создаем ответ
        StudentDataResponse response = new StudentDataResponse();
        response.setId(savedStudent.getId());
        response.setFullName(savedStudent.getName());
        response.setPassport(savedStudent.getPassport());

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<StudentDataResponse> getStudentDataByIdFromData(Long id) {
        // Ищем студента в БД
        Optional<Student> studentOpt = studentRepository.findById(id);

        if (studentOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Получаем найденного студента
        Student student = studentOpt.get();

        // Создаем ответ
        StudentDataResponse response = new StudentDataResponse();
        response.setId(student.getId());
        response.setFullName(student.getName());
        response.setPassport(student.getPassport());

        return ResponseEntity.ok(response);
    }
}