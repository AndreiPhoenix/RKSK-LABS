package ru.andrei.data.repository;

import ru.andrei.data.entity.UserEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface UserEventRepository extends JpaRepository<UserEvent, Long> {

    List<UserEvent> findByEventTimeAfter(LocalDateTime time);

    List<UserEvent> findByEventType(String eventType);
}