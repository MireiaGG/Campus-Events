
package com.Campus.Events.service;

import com.Campus.Events.dto.EventDTO;
import com.Campus.Events.entity.Event;
import com.Campus.Events.enums.EventStatus;
import com.Campus.Events.mapper.EventMapper;
import com.Campus.Events.repository.EventRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EventService {

    private final EventRepository eventRepository;
    private final EventMapper eventMapper;

    // Constructor: inyección de dependencias
    public EventService(EventRepository eventRepository,
                        EventMapper eventMapper) {
        this.eventRepository = eventRepository;
        this.eventMapper = eventMapper;
    }

    // Obtener todos los eventos
    @Transactional(readOnly = true)
    public List<EventDTO> getAllEvents() {

        return eventRepository.findAll()
                .stream()
                .map(eventMapper::toDTO)
                .toList();
    }

    // Obtener un evento por su ID
    @Transactional(readOnly = true)
    public EventDTO getEventById(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado el evento con ID: " + id
                        )
                );

        return eventMapper.toDTO(event);
    }

    // Crear un evento
    public EventDTO createEvent(EventDTO eventDTO) {

        Event event = eventMapper.toEntity(eventDTO);

        Event savedEvent = eventRepository.save(event);

        return eventMapper.toDTO(savedEvent);
    }

    // Actualizar un evento
    public EventDTO updateEvent(Long id, EventDTO eventDTO) {

        Event existingEvent = eventRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado el evento con ID: " + id
                        )
                );

        eventMapper.updateEntity(eventDTO, existingEvent);

        Event updatedEvent = eventRepository.save(existingEvent);

        return eventMapper.toDTO(updatedEvent);
    }

    // Eliminar un evento
    public void deleteEvent(Long id) {

        Event event = eventRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado el evento con ID: " + id
                        )
                );

        eventRepository.delete(event);
    }

    // Buscar eventos por estado
    @Transactional(readOnly = true)
    public List<EventDTO> getEventsByStatus(EventStatus status) {

        return eventRepository.findByStatus(status)
                .stream()
                .map(eventMapper::toDTO)
                .toList();
    }

    // Buscar eventos por ubicación
    @Transactional(readOnly = true)
    public List<EventDTO> getEventsByLocation(String location) {

        return eventRepository
                .findByLocationContainingIgnoreCase(location)
                .stream()
                .map(eventMapper::toDTO)
                .toList();
    }
}
