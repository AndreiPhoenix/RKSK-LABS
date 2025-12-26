package ru.zelinskaia.gate_service.client;

import ru.zelinskaia.gate_service.model.StudentCreateRequest;
import ru.zelinskaia.gate_service.model.StudentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "data-service", url = "${data-service.url}")
public interface DataServiceClient {

    @PostMapping("/students")
    StudentResponse createStudent(@RequestBody StudentCreateRequest request);

    @GetMapping("/students/{studentId}")
    StudentResponse getStudentById(@PathVariable("studentId") Long studentId);
}