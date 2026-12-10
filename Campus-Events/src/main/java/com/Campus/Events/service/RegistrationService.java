
package com.Campus.Events.service;

import com.Campus.Events.dto.RegistrationDTO;
import com.Campus.Events.dto.RegistrationRequestDTO;
import com.Campus.Events.entity.Event;
import com.Campus.Events.entity.Participant;
import com.Campus.Events.entity.Registration;
import com.Campus.Events.enums.RegistrationStatus;
import com.Campus.Events.mapper.RegistrationMapper;
import com.Campus.Events.repository.EventRepository;
import com.Campus.Events.repository.ParticipantRepository;
import com.Campus.Events.repository.RegistrationRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final ParticipantRepository participantRepository;
    private final RegistrationMapper registrationMapper;

    public RegistrationService(
            RegistrationRepository registrationRepository,
            EventRepository eventRepository,
            ParticipantRepository participantRepository,
            RegistrationMapper registrationMapper) {

        this.registrationRepository = registrationRepository;
        this.eventRepository = eventRepository;
        this.participantRepository = participantRepository;
        this.registrationMapper = registrationMapper;
    }

    // Obtener todas las inscripciones
    @Transactional(readOnly = true)
    public List<RegistrationDTO> getAllRegistrations() {
        return registrationRepository.findAll()
                .stream()
                .map(registrationMapper::toDTO)
                .toList();
    }

    // Obtener una inscripción por ID
    @Transactional(readOnly = true)
    public RegistrationDTO getRegistrationById(Long id) {
        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado la inscripción con ID: " + id));

        return registrationMapper.toDTO(registration);
    }

    // Crear una inscripción
    public RegistrationDTO createRegistration(RegistrationRequestDTO requestDTO) {

        Long eventId = requestDTO.getEventId();
        Long participantId = requestDTO.getParticipantId();

        // Comprobar que el evento existe
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado el evento con ID: " + eventId));

        // Comprobar que el participante existe
        Participant participant = participantRepository.findById(participantId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado el participante con ID: " + participantId));

        // Comprobar que no existe ya una inscripción
        if (registrationRepository.existsByEventIdAndParticipantId(eventId, participantId)) {
            throw new IllegalArgumentException(
                    "El participante ya está inscrito en este evento");
        }

        // Crear la inscripción
        Registration registration = new Registration();

        registration.setEvent(event);
        registration.setParticipant(participant);
        registration.setRegistrationDate(LocalDateTime.now());
        registration.setStatus(RegistrationStatus.REGISTERED);

        Registration savedRegistration = registrationRepository.save(registration);

        return registrationMapper.toDTO(savedRegistration);
    }

    // Cambiar el estado de una inscripción
    public RegistrationDTO updateRegistrationStatus(
            Long id, RegistrationStatus newStatus) {

        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado la inscripción con ID: " + id));

        registration.setStatus(newStatus);

        Registration updatedRegistration = registrationRepository.save(registration);

        return registrationMapper.toDTO(updatedRegistration);
    }

    // Cancelar una inscripción
    public RegistrationDTO cancelRegistration(Long id) {
        return updateRegistrationStatus(id, RegistrationStatus.CANCELLED);
    }

    // Obtener inscripciones de un evento
    @Transactional(readOnly = true)
    public List<RegistrationDTO> getRegistrationsByEvent(Long eventId) {

        return registrationRepository.findByEventId(eventId)
                .stream()
                .map(registrationMapper::toDTO)
                .toList();
    }

    // Obtener inscripciones de un participante
    @Transactional(readOnly = true)
    public List<RegistrationDTO> getRegistrationsByParticipant(Long participantId) {

        return registrationRepository.findByParticipantId(participantId)
                .stream()
                .map(registrationMapper::toDTO)
                .toList();
    }

    // Obtener inscripciones por estado
    @Transactional(readOnly = true)
    public List<RegistrationDTO> getRegistrationsByStatus(RegistrationStatus status) {

        return registrationRepository.findByStatus(status)
                .stream()
                .map(registrationMapper::toDTO)
                .toList();
    }

    // Eliminar una inscripción
    public void deleteRegistration(Long id) {

        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No se ha encontrado la inscripción con ID: " + id));

        registrationRepository.delete(registration);
    }
}
