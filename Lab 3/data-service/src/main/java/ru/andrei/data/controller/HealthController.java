package ru.andrei.data.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;

@RestController
@RequestMapping("/api/v1/health")
@RequiredArgsConstructor
public class HealthController {

    private final DataSource dataSource;

    @GetMapping
    public ResponseEntity<String> healthCheck() {
        try (Connection conn = dataSource.getConnection()) {
            if (conn.isValid(2000)) {
                return ResponseEntity.ok("✅ Data Service is UP and connected to PostgreSQL");
            } else {
                return ResponseEntity.status(503).body("❌ Cannot connect to PostgreSQL");
            }
        } catch (Exception e) {
            return ResponseEntity.status(503).body("❌ Database connection error: " + e.getMessage());
        }
    }
}