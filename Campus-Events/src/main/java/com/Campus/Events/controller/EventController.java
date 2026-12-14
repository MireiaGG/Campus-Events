
package com.Campus.Events.controller;

import com.Campus.Events.dto.EventDTO;
import com.Campus.Events.enums.EventStatus;
import com.Campus.Events.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // Obtener todos los eventos
    @GetMapping
    public ResponseEntity<List<EventDTO>> getAllEvents() {
        return ResponseEntity.ok(eventService.getAllEvents());
    }

    // Obtener un evento por ID
    @GetMapping("/{id}")
    public ResponseEntity<EventDTO> getEventById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    // Crear un evento
    @PostMapping
    public ResponseEntity<EventDTO> createEvent(
            @RequestBody EventDTO eventDTO) {

        EventDTO createdEvent = eventService.createEvent(eventDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdEvent);
    }

    // Actualizar un evento
    @PutMapping("/{id}")
    public ResponseEntity<EventDTO> updateEvent(
            @PathVariable Long id,
            @RequestBody EventDTO eventDTO) {

        return ResponseEntity.ok(
                eventService.updateEvent(id, eventDTO)
        );
    }

    // Eliminar un evento
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    // Buscar eventos por estado
    @GetMapping("/status/{status}")
    public ResponseEntity<List<EventDTO>> getEventsByStatus(
            @PathVariable EventStatus status) {

        return ResponseEntity.ok(
                eventService.getEventsByStatus(status)
        );
    }

    // Buscar eventos por ubicación
    @GetMapping("/location")
    public ResponseEntity<List<EventDTO>> getEventsByLocation(
            @RequestParam String location) {

        return ResponseEntity.ok(
                eventService.getEventsByLocation(location)
        );
    }
}
