package ru.andrei.data.service;

import ru.andrei.data.entity.UserEvent;
import ru.andrei.data.repository.UserEventRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserEventService {

    private final UserEventRepository repository;

    public List<UserEvent> getAllEvents() {
        return repository.findAll();
    }

    public List<UserEvent> getEventsAfter(LocalDateTime dateTime) {
        return repository.findByEventTimeAfter(dateTime);
    }

    public UserEvent saveEvent(UserEvent event) {
        return repository.save(event);
    }

    public List<UserEvent> saveAllEvents(List<UserEvent> events) {
        return repository.saveAll(events);
    }

    @Transactional
    public void deleteEventsBefore(LocalDateTime dateTime) {
        List<UserEvent> events = repository.findByEventTimeAfter(dateTime);
        repository.deleteAll(events);
    }
}