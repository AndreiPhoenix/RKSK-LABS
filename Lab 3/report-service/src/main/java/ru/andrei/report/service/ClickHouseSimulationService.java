package ru.andrei.report.service;

import ru.andrei.report.dto.UserEventDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Slf4j
@Service
public class ClickHouseSimulationService {

    private final List<UserEventDTO> storedEvents = new CopyOnWriteArrayList<>();
    private int totalEventsProcessed = 0;

    public int saveEvents(List<UserEventDTO> events) {
        if (events == null || events.isEmpty()) {
            log.info("No events to save");
            return 0;
        }

        log.info("📊 Processing {} events (simulation mode)", events.size());

        // Симулируем обработку
        for (UserEventDTO event : events) {
            storedEvents.add(event);
            totalEventsProcessed++;

            log.debug("Simulated save: {} at {}",
                    event.getEventType(),
                    event.getEventTime());
        }

        log.info("✅ Successfully processed {} events. Total: {}",
                events.size(), totalEventsProcessed);

        return events.size();
    }

    public List<UserEventDTO> getAllEvents() {
        return new ArrayList<>(storedEvents);
    }

    public int getTotalEventsCount() {
        return storedEvents.size();
    }

    public int getTotalEventsProcessed() {
        return totalEventsProcessed;
    }

    public List<UserEventDTO> getEventsByType(String eventType) {
        return storedEvents.stream()
                .filter(event -> event.getEventType().equalsIgnoreCase(eventType))
                .toList();
    }

    public void clearAllEvents() {
        storedEvents.clear();
        log.info("🗑️ All events cleared");
    }

    public List<UserEventDTO> generateTestData() {
        List<UserEventDTO> testData = List.of(
                new UserEventDTO("LOGIN", LocalDateTime.now().minusMinutes(10)),
                new UserEventDTO("LOGOUT", LocalDateTime.now().minusMinutes(9)),
                new UserEventDTO("PURCHASE", LocalDateTime.now().minusMinutes(8)),
                new UserEventDTO("VIEW_PRODUCT", LocalDateTime.now().minusMinutes(7)),
                new UserEventDTO("ADD_TO_CART", LocalDateTime.now().minusMinutes(6))
        );

        storedEvents.addAll(testData);
        totalEventsProcessed += testData.size();

        return testData;
    }
}