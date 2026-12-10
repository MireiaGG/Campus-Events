
package com.Campus.Events.service;

import com.Campus.Events.dto.ParticipantDTO;
import com.Campus.Events.entity.Participant;
import com.Campus.Events.mapper.ParticipantMapper;
import com.Campus.Events.repository.ParticipantRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ParticipantService {

    private final ParticipantRepository participantRepository;
    private final ParticipantMapper participantMapper;

    // Constructor e inyección de dependencias
    public ParticipantService(ParticipantRepository participantRepository,
                              ParticipantMapper participantMapper) {
        this.participantRepository = participantRepository;
        this.participantMapper = participantMapper;
    }

    // Obtener todos los participantes
    @Transactional(readOnly = true)
    public List<ParticipantDTO> getAllParticipants() {

        return participantRepository.findAll()
                .stream()
                .map(participantMapper::toDTO)
                .toList();
    }

    // Buscar participante por ID
    @Transactional(readOnly = true)
    public ParticipantDTO getParticipantById(Long id) {

        Participant participant = participantRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado el participante con ID: " + id
                        )
                );

        return participantMapper.toDTO(participant);
    }

    // Crear participante
    public ParticipantDTO createParticipant(ParticipantDTO participantDTO) {

        if (participantRepository.existsByEmail(participantDTO.getEmail())) {
            throw new IllegalArgumentException(
                    "Ya existe un participante con ese correo electrónico"
            );
        }

        Participant participant = participantMapper.toEntity(participantDTO);

        Participant savedParticipant = participantRepository.save(participant);

        return participantMapper.toDTO(savedParticipant);
    }

    // Actualizar participante
    public ParticipantDTO updateParticipant(Long id,
                                            ParticipantDTO participantDTO) {

        Participant existingParticipant = participantRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado el participante con ID: " + id
                        )
                );

        boolean emailAlreadyExists = participantRepository
                .findByEmail(participantDTO.getEmail())
                .filter(participant -> !participant.getId().equals(id))
                .isPresent();

        if (emailAlreadyExists) {
            throw new IllegalArgumentException(
                    "El correo electrónico ya pertenece a otro participante"
            );
        }

        participantMapper.updateEntity(participantDTO, existingParticipant);

        Participant updatedParticipant =
                participantRepository.save(existingParticipant);

        return participantMapper.toDTO(updatedParticipant);
    }

    // Eliminar participante
    public void deleteParticipant(Long id) {

        Participant participant = participantRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado el participante con ID: " + id
                        )
                );

        participantRepository.delete(participant);
    }

    // Buscar participante por email
    @Transactional(readOnly = true)
    public ParticipantDTO getParticipantByEmail(String email) {

        Participant participant = participantRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado ningún participante con el correo: " + email
                        )
                );

        return participantMapper.toDTO(participant);
    }
}
