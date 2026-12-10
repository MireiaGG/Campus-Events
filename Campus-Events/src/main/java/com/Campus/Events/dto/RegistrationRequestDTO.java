
package com.Campus.Events.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class RegistrationRequestDTO {

    @NotNull(message = "El ID del evento es obligatorio")
    @Positive(message = "El ID del evento debe ser positivo")
    private Long eventId;

    @NotNull(message = "El ID del participante es obligatorio")
    @Positive(message = "El ID del participante debe ser positivo")
    private Long participantId;

    public RegistrationRequestDTO() {
    }

    public RegistrationRequestDTO(Long eventId, Long participantId) {
        this.eventId = eventId;
        this.participantId = participantId;
    }

    public Long getEventId() {
        return eventId;
    }

    public void setEventId(Long eventId) {
        this.eventId = eventId;
    }

    public Long getParticipantId() {
        return participantId;
    }

    public void setParticipantId(Long participantId) {
        this.participantId = participantId;
    }
}
