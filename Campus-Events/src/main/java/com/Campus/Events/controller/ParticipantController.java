
package com.Campus.Events.controller;

import com.Campus.Events.dto.ParticipantDTO;
import com.Campus.Events.service.ParticipantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    private final ParticipantService participantService;

    public ParticipantController(ParticipantService participantService) {
        this.participantService = participantService;
    }

    // Obtener todos los participantes
    @GetMapping
    public ResponseEntity<List<ParticipantDTO>> getAllParticipants() {
        return ResponseEntity.ok(
                participantService.getAllParticipants()
        );
    }

    // Obtener participante por ID
    @GetMapping("/{id}")
    public ResponseEntity<ParticipantDTO> getParticipantById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                participantService.getParticipantById(id)
        );
    }

    // Crear participante
    @PostMapping
    public ResponseEntity<ParticipantDTO> createParticipant(
            @RequestBody ParticipantDTO participantDTO) {

        ParticipantDTO createdParticipant =
                participantService.createParticipant(participantDTO);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdParticipant);
    }

    // Actualizar participante
    @PutMapping("/{id}")
    public ResponseEntity<ParticipantDTO> updateParticipant(
            @PathVariable Long id,
            @RequestBody ParticipantDTO participantDTO) {

        return ResponseEntity.ok(
                participantService.updateParticipant(id, participantDTO)
        );
    }

    // Eliminar participante
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParticipant(
            @PathVariable Long id) {

        participantService.deleteParticipant(id);
        return ResponseEntity.noContent().build();
    }

    // Buscar participante por email
    @GetMapping("/email")
    public ResponseEntity<ParticipantDTO> getParticipantByEmail(
            @RequestParam String email) {

        return ResponseEntity.ok(
                participantService.getParticipantByEmail(email)
        );
    }
}
