
package com.Campus.Events.mapper;

import com.Campus.Events.dto.EventDTO;
import com.Campus.Events.entity.Event;
import org.springframework.stereotype.Component;

@Component
public class EventMapper {

    // Convierte una entidad Event en un EventDTO
    public EventDTO toDTO(Event event) {

        if (event == null) {
            return null;
        }

        return new EventDTO(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getLocation(),
                event.getStartDateTime(),
                event.getEndDateTime(),
                event.getStatus()
        );
    }

    // Convierte un EventDTO en una entidad Event
    public Event toEntity(EventDTO eventDTO) {

        if (eventDTO == null) {
            return null;
        }

        Event event = new Event();

        event.setTitle(eventDTO.getTitle());
        event.setDescription(eventDTO.getDescription());
        event.setLocation(eventDTO.getLocation());
        event.setStartDateTime(eventDTO.getStartDateTime());
        event.setEndDateTime(eventDTO.getEndDateTime());
        event.setStatus(eventDTO.getStatus());

        return event;
    }

    // Actualiza una entidad existente con los datos del DTO
    public void updateEntity(EventDTO eventDTO, Event event) {

        event.setTitle(eventDTO.getTitle());
        event.setDescription(eventDTO.getDescription());
        event.setLocation(eventDTO.getLocation());
        event.setStartDateTime(eventDTO.getStartDateTime());
        event.setEndDateTime(eventDTO.getEndDateTime());
        event.setStatus(eventDTO.getStatus());
    }
}
