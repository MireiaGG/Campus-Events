
package com.Campus.Events.mapper;

import com.Campus.Events.dto.ParticipantDTO;
import com.Campus.Events.entity.Participant;
import org.springframework.stereotype.Component;

@Component
public class ParticipantMapper {

    // Convertir Participant en ParticipantDTO
    public ParticipantDTO toDTO(Participant participant) {

        if (participant == null) {
            return null;
        }

        return new ParticipantDTO(
                participant.getId(),
                participant.getName(),
                participant.getEmail()
        );
    }

    // Convertir ParticipantDTO en Participant
    public Participant toEntity(ParticipantDTO participantDTO) {

        if (participantDTO == null) {
            return null;
        }

        Participant participant = new Participant();

        participant.setName(participantDTO.getName());
        participant.setEmail(participantDTO.getEmail());

        return participant;
    }

    // Actualizar un participante existente
    public void updateEntity(ParticipantDTO participantDTO,
                             Participant participant) {

        participant.setName(participantDTO.getName());
        participant.setEmail(participantDTO.getEmail());
    }
}
