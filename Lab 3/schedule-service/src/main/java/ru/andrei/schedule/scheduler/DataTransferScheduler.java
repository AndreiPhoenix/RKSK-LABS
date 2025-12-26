package ru.andrei.schedule.scheduler;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataTransferScheduler {

    private final RestTemplate restTemplate;

    @Scheduled(fixedDelay = 30000)  // Каждые 30 секунд
    public void transferData() {
        log.info("🔄 Test scheduler running at {}", LocalDateTime.now());

        try {
            // Просто тестируем подключение
            String dataUrl = "http://localhost:8085/api/v1/events";
            String reportUrl = "http://localhost:8086/api/events";

            log.info("Testing connection to: {}", dataUrl);
            Object data = restTemplate.getForObject(dataUrl, Object.class);
            log.info("Data service response: {}", data != null ? "OK" : "Empty");

        } catch (Exception e) {
            log.error("Connection error: {}", e.getMessage());
        }
    }
}