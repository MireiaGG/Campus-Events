
package com.Campus.Events.repository;

import com.Campus.Events.entity.Registration;
import com.Campus.Events.enums.RegistrationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    List<Registration> findByEventId(Long eventId);

    List<Registration> findByParticipantId(Long participantId);

    boolean existsByEventIdAndParticipantId(Long eventId, Long participantId);

    List<Registration> findByStatus(RegistrationStatus status);

}
