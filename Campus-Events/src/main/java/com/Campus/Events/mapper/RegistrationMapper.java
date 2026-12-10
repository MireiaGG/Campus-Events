
package com.Campus.Events.mapper;

import com.Campus.Events.dto.RegistrationDTO;
import com.Campus.Events.entity.Registration;
import org.springframework.stereotype.Component;

@Component
public class RegistrationMapper {

    // Convertir Registration en RegistrationDTO
    public RegistrationDTO toDTO(Registration registration) {

        if (registration == null) {
            return null;
        }

        return new RegistrationDTO(
                registration.getId(),
                registration.getEvent().getId(),
                registration.getParticipant().getId(),
                registration.getRegistrationDate(),
                registration.getStatus()
        );
    }

}
