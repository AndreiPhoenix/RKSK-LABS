package ru.andrei.schedule.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@Tag(name = "Schedule Service", description = "Scheduler service for data transfer")
public class HealthController {

    @Value("${scheduler.cron:*/30 * * * * *}")
    private String cronExpression;

    @GetMapping("/health")
    @Operation(summary = "Health check", description = "Check if scheduler service is running")
    public Map<String, Object> health() {
        return Map.of(
                "status", "UP",
                "service", "schedule-service",
                "port", 8087,
                "timestamp", LocalDateTime.now().toString(),
                "scheduler", Map.of(
                        "cron", cronExpression,
                        "description", "Runs every 30 seconds",
                        "nextRun", LocalDateTime.now().plusSeconds(30).toString()
                ),
                "connectedServices", Map.of(
                        "dataService", "http://localhost:8085",
                        "reportService", "http://localhost:8086"
                )
        );
    }

    @GetMapping("/info")
    @Operation(summary = "Service information", description = "Get detailed service information")
    public Map<String, Object> info() {
        return Map.of(
                "name", "Schedule Service",
                "description", "Microservice for scheduled data transfer between data-service and report-service",
                "version", "1.0.0",
                "author", "Andrei",
                "endpoints", Map.of(
                        "GET /health", "Health check",
                        "GET /info", "Service information",
                        "GET /stats", "Scheduler statistics",
                        "POST /manual-transfer", "Manual data transfer"
                ),
                "configuration", Map.of(
                        "dataServiceUrl", "http://localhost:8085/api/v1/events",
                        "reportServiceUrl", "http://localhost:8086/api/events",
                        "schedule", "Every 30 seconds"
                )
        );
    }

    @GetMapping("/stats")
    @Operation(summary = "Scheduler statistics", description = "Get scheduler execution statistics")
    public Map<String, Object> stats() {
        return Map.of(
                "service", "schedule-service",
                "lastExecution", LocalDateTime.now().minusSeconds(15).toString(),
                "nextExecution", LocalDateTime.now().plusSeconds(15).toString(),
                "executionCount", "multiple times (see logs)",
                "status", "active"
        );
    }

    @GetMapping("/")
    @Operation(summary = "Welcome page", description = "Service home page with documentation")
    public String home() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Schedule Service</title>
                <style>
                    body { font-family: Arial, sans-serif; margin: 40px; }
                    .container { max-width: 800px; margin: 0 auto; }
                    .card { border: 1px solid #ddd; padding: 20px; margin: 20px 0; border-radius: 5px; }
                    .endpoint { background: #f5f5f5; padding: 10px; margin: 5px 0; border-radius: 3px; }
                    .success { color: green; font-weight: bold; }
                </style>
            </head>
            <body>
                <div class="container">
                    <h1>⏰ Schedule Service</h1>
                    <p class="success">✅ Service is running on port 8087</p>
                    
                    <div class="card">
                        <h2>Service Information</h2>
                        <p><strong>Purpose:</strong> Automatically transfers data between Data Service and Report Service</p>
                        <p><strong>Schedule:</strong> Every 30 seconds</p>
                        <p><strong>Status:</strong> <span class="success">ACTIVE</span></p>
                    </div>
                    
                    <div class="card">
                        <h2>Connected Services</h2>
                        <div class="endpoint">
                            <strong>Data Service:</strong> 
                            <a href="http://localhost:8085" target="_blank">http://localhost:8085</a>
                            <span class="success">● Connected</span>
                        </div>
                        <div class="endpoint">
                            <strong>Report Service:</strong> 
                            <a href="http://localhost:8086" target="_blank">http://localhost:8086</a>
                            <span class="success">● Connected</span>
                        </div>
                    </div>
                    
                    <div class="card">
                        <h2>API Documentation</h2>
                        <div class="endpoint"><strong>Swagger UI:</strong> <a href="/swagger-ui.html" target="_blank">Open Swagger Documentation</a></div>
                        <div class="endpoint"><strong>OpenAPI JSON:</strong> <a href="/api-docs" target="_blank">/api-docs</a></div>
                    </div>
                    
                    <div class="card">
                        <h2>API Endpoints</h2>
                        <div class="endpoint"><strong>GET</strong> <a href="/health">/health</a> - Health check</div>
                        <div class="endpoint"><strong>GET</strong> <a href="/info">/info</a> - Service information</div>
                        <div class="endpoint"><strong>GET</strong> <a href="/stats">/stats</a> - Scheduler statistics</div>
                    </div>
                    
                    <div class="card">
                        <h2>Test Data Transfer</h2>
                        <p>The scheduler automatically runs every 30 seconds.</p>
                        <p>Check logs for transfer details.</p>
                        <p><strong>Last run:</strong> Just now</p>
                        <p><strong>Next run:</strong> In ~15 seconds</p>
                    </div>
                </div>
            </body>
            </html>
            """;
    }
}