package ru.andrei.schedule.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Manual Transfer", description = "Manual data transfer operations")
public class ManualTransferController {

    private final RestTemplate restTemplate;

    @PostMapping("/manual-transfer")
    @Operation(summary = "Manual data transfer", description = "Manually trigger data transfer between services")
    public Map<String, Object> manualTransfer() {
        try {
            // 1. Получаем данные из data-service
            String dataUrl = "http://localhost:8085/api/v1/events";
            List<Map<String, Object>> events = restTemplate.getForObject(dataUrl, List.class);

            if (events == null || events.isEmpty()) {
                return Map.of(
                        "status", "success",
                        "message", "No data to transfer",
                        "timestamp", LocalDateTime.now().toString(),
                        "eventsTransferred", 0
                );
            }

            // 2. Отправляем данные в report-service
            String reportUrl = "http://localhost:8086/api/events";
            Map<String, Object> response = restTemplate.postForObject(
                    reportUrl,
                    events,
                    Map.class
            );

            return Map.of(
                    "status", "success",
                    "message", "Manual transfer completed",
                    "timestamp", LocalDateTime.now().toString(),
                    "eventsTransferred", events.size(),
                    "dataService", dataUrl,
                    "reportService", reportUrl,
                    "reportServiceResponse", response != null ? response : "No response"
            );

        } catch (Exception e) {
            return Map.of(
                    "status", "error",
                    "message", "Transfer failed: " + e.getMessage(),
                    "timestamp", LocalDateTime.now().toString(),
                    "eventsTransferred", 0
            );
        }
    }

    @PostMapping("/test-transfer")
    @Operation(summary = "Test transfer", description = "Test data transfer with sample data")
    public Map<String, Object> testTransfer() {
        try {
            // Создаем тестовые данные
            List<Map<String, Object>> testData = List.of(
                    Map.of(
                            "eventType", "MANUAL_TEST",
                            "eventTime", LocalDateTime.now().toString(),
                            "source", "manual-transfer-api"
                    ),
                    Map.of(
                            "eventType", "SCHEDULER_TEST",
                            "eventTime", LocalDateTime.now().minusMinutes(1).toString(),
                            "source", "manual-transfer-api"
                    )
            );

            // Отправляем в report-service
            String reportUrl = "http://localhost:8086/api/events";
            Map<String, Object> response = restTemplate.postForObject(
                    reportUrl,
                    testData,
                    Map.class
            );

            return Map.of(
                    "status", "success",
                    "message", "Test transfer completed",
                    "timestamp", LocalDateTime.now().toString(),
                    "testEventsCreated", testData.size(),
                    "reportServiceResponse", response != null ? response : "No response"
            );

        } catch (Exception e) {
            return Map.of(
                    "status", "error",
                    "message", "Test transfer failed: " + e.getMessage(),
                    "timestamp", LocalDateTime.now().toString()
            );
        }
    }
}