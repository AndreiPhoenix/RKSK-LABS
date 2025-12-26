package ru.andrei.report.controller;

import ru.andrei.report.dto.UserEventDTO;
import ru.andrei.report.service.ClickHouseSimulationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Analytics API", description = "API for analytics (ClickHouse simulation)")
public class AnalyticsController {

    private final ClickHouseSimulationService simulationService;

    @PostMapping("/events")
    @Operation(summary = "Save events to analytics storage")
    public ResponseEntity<Map<String, Object>> saveEvents(@RequestBody List<UserEventDTO> events) {
        int saved = simulationService.saveEvents(events);
        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "Processed " + saved + " events",
                "totalProcessed", simulationService.getTotalEventsProcessed(),
                "currentStorage", simulationService.getTotalEventsCount(),
                "mode", "simulation"
        ));
    }

    @GetMapping("/events")
    @Operation(summary = "Get all stored events")
    public ResponseEntity<List<UserEventDTO>> getAllEvents() {
        return ResponseEntity.ok(simulationService.getAllEvents());
    }

    @GetMapping("/events/count")
    @Operation(summary = "Get total events count")
    public ResponseEntity<Map<String, Object>> getEventsCount() {
        return ResponseEntity.ok(Map.of(
                "totalEvents", simulationService.getTotalEventsCount(),
                "totalProcessed", simulationService.getTotalEventsProcessed()
        ));
    }

    @GetMapping("/events/type/{eventType}")
    @Operation(summary = "Get events by type")
    public ResponseEntity<List<UserEventDTO>> getEventsByType(@PathVariable String eventType) {
        return ResponseEntity.ok(simulationService.getEventsByType(eventType));
    }

    @PostMapping("/events/test")
    @Operation(summary = "Generate test data")
    public ResponseEntity<Map<String, Object>> generateTestData() {
        List<UserEventDTO> testData = simulationService.generateTestData();
        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "Generated " + testData.size() + " test events",
                "events", testData,
                "totalEvents", simulationService.getTotalEventsCount()
        ));
    }

    @DeleteMapping("/events")
    @Operation(summary = "Clear all events")
    public ResponseEntity<Map<String, Object>> clearEvents() {
        simulationService.clearAllEvents();
        return ResponseEntity.ok(Map.of(
                "status", "success",
                "message", "All events cleared"
        ));
    }

    @GetMapping("/health")
    @Operation(summary = "Health check")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("✅ Report Service is UP! (Simulation mode)");
    }

    @GetMapping("/")
    @Operation(summary = "Welcome page")
    public ResponseEntity<Map<String, Object>> welcome() {
        return ResponseEntity.ok(Map.of(
                "service", "report-service",
                "status", "running",
                "port", 8086,
                "mode", "simulation",
                "endpoints", Map.of(
                        "health", "/api/health",
                        "saveEvents", "POST /api/events",
                        "getEvents", "GET /api/events",
                        "stats", "GET /api/events/count",
                        "testData", "POST /api/events/test",
                        "swagger", "/swagger-ui.html"
                )
        ));
    }
}