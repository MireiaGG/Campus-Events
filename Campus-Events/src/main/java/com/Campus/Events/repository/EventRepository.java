
package com.Campus.Events.repository;

import com.Campus.Events.entity.Event;
import com.Campus.Events.enums.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByStatus(EventStatus status);

    List<Event> findByLocationContainingIgnoreCase(String location);

}
