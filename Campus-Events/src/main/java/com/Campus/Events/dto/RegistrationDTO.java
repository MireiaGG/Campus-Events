
package com.Campus.Events.dto;

import com.Campus.Events.enums.RegistrationStatus;
import java.time.LocalDateTime;

public class RegistrationDTO {

    private Long id;
    private Long eventId;
    private Long participantId;
    private LocalDateTime registrationDate;
    private RegistrationStatus status;

    public RegistrationDTO() {
    }

    public RegistrationDTO(Long id, Long eventId, Long participantId,
                           LocalDateTime registrationDate,
                           RegistrationStatus status) {
        this.id = id;
        this.eventId = eventId;
        this.participantId = participantId;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public RegistrationStatus getStatus() {
        return status;
    }

    public void setStatus(RegistrationStatus status) {
        this.status = status;
    }
}
