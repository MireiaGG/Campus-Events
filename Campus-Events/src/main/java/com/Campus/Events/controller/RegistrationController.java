
package com.Campus.Events.controller;

import com.Campus.Events.dto.RegistrationDTO;
import com.Campus.Events.dto.RegistrationRequestDTO;
import com.Campus.Events.enums.RegistrationStatus;
import com.Campus.Events.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }

    // Obtener todas las inscripciones
    @GetMapping
    public ResponseEntity<List<RegistrationDTO>> getAllRegistrations() {
        return ResponseEntity.ok(
                registrationService.getAllRegistrations()
        );
    }

    // Obtener inscripción por ID
    @GetMapping("/{id}")
    public ResponseEntity<RegistrationDTO> getRegistrationById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                registrationService.getRegistrationById(id)
        );
    }

    // Crear inscripción
    @PostMapping
    public ResponseEntity<?> createRegistration(
            @Valid @RequestBody RegistrationRequestDTO requestDTO) {

        try {
            RegistrationDTO createdRegistration =
                    registrationService.createRegistration(requestDTO);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(createdRegistration);

        } catch (IllegalArgumentException exception) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body(Map.of("error", exception.getMessage()));
        }
    }

    // Cambiar el estado de una inscripción
    @PatchMapping("/{id}/status")
    public ResponseEntity<RegistrationDTO> updateRegistrationStatus(
            @PathVariable Long id,
            @RequestParam RegistrationStatus status) {

        return ResponseEntity.ok(
                registrationService.updateRegistrationStatus(id, status)
        );
    }

    // Cancelar inscripción
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<RegistrationDTO> cancelRegistration(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                registrationService.cancelRegistration(id)
        );
    }

    // Obtener inscripciones de un evento
    @GetMapping("/event/{eventId}")
    public ResponseEntity<List<RegistrationDTO>> getRegistrationsByEvent(
            @PathVariable Long eventId) {

        return ResponseEntity.ok(
                registrationService.getRegistrationsByEvent(eventId)
        );
    }

    // Obtener inscripciones de un participante
    @GetMapping("/participant/{participantId}")
    public ResponseEntity<List<RegistrationDTO>> getRegistrationsByParticipant(
            @PathVariable Long participantId) {

        return ResponseEntity.ok(
                registrationService.getRegistrationsByParticipant(participantId)
        );
    }

    // Buscar inscripciones por estado
    @GetMapping("/status/{status}")
    public ResponseEntity<List<RegistrationDTO>> getRegistrationsByStatus(
            @PathVariable RegistrationStatus status) {

        return ResponseEntity.ok(
                registrationService.getRegistrationsByStatus(status)
        );
    }

    // Eliminar inscripción
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRegistration(
            @PathVariable Long id) {

        registrationService.deleteRegistration(id);
        return ResponseEntity.noContent().build();
    }
}
