package ru.andrei.data.controller;

import ru.andrei.data.entity.UserEvent;
import ru.andrei.data.service.UserEventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Tag(name = "User Events", description = "User Events management API")
public class UserEventController {

    private final UserEventService eventService;

    @GetMapping
    @Operation(summary = "Get all user events")
    public ResponseEntity<List<UserEvent>> getAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    @PostMapping("/batch")
    @Operation(summary = "Create multiple events")
    public ResponseEntity<List<UserEvent>> createEvents(@RequestBody List<UserEvent> events) {
        return ResponseEntity.ok(eventService.saveAllEvents(events));
    }

    @PostMapping
    @Operation(summary = "Create a single event")
    public ResponseEntity<UserEvent> createEvent(@RequestBody UserEvent event) {
        return ResponseEntity.ok(eventService.saveEvent(event));
    }
}