package com.example.formation.services.Impl;

import com.example.formation.dao.SessionDao;
import com.example.formation.dto.SessionRequestDto;
import com.example.formation.dto.SessionResponseDto;
import com.example.formation.exceptions.EntityNotFoundException;
import com.example.formation.mappers.SessionMapper;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.models.SessionEntity;
import com.example.formation.services.fascade.SessionService;
import com.example.formation.specifications.SessionSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SessionServiceImpl implements SessionService {

    private final SessionDao sessionDao;
    private final SessionMapper mapper;

    @Autowired
    public SessionServiceImpl(SessionDao sessionDao, SessionMapper mapper) {
        this.sessionDao = sessionDao;
        this.mapper = mapper;
    }

    @Override
    public SessionResponseDto save(SessionRequestDto sessionRequestDto) {
        SessionEntity sessionEntity = mapper.toEntity(sessionRequestDto);
        SessionEntity saved = sessionDao.save(sessionEntity);
        return mapper.toDto(saved);
    }

    @Override
    public SessionResponseDto update(SessionRequestDto sessionRequestDto, Long id) {
        SessionEntity sessionEntity = sessionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Session not found with id " + id));

        sessionEntity.setDebut(sessionRequestDto.getDebut());
        sessionEntity.setFin(sessionRequestDto.getFin());
        sessionEntity.setNbreTotalFormation(sessionRequestDto.getNbreTotalFormation());
        sessionEntity.setPrixTotalFormation(sessionRequestDto.getPrixTotalFormation());
        sessionEntity.setSomDepenses(sessionRequestDto.getSomDepenses());
        sessionEntity.setStatut(sessionRequestDto.getStatut());
        sessionEntity.setDateCreation(sessionRequestDto.getDateCreation());
        sessionEntity.setDateModification(sessionRequestDto.getDateModification());
        sessionEntity.setDateArchivage(sessionRequestDto.getDateArchivage());

        SessionEntity updated = sessionDao.save(sessionEntity);
        return mapper.toDto(updated);
    }

    @Override
    public void delete(Long id) {
        if (!sessionDao.existsById(id)) {
            throw new EntityNotFoundException("Session not found with id " + id);
        }
        sessionDao.deleteById(id);
    }

    @Override
    public SessionResponseDto findById(Long id) {
        SessionEntity sessionEntity = sessionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Session not found with id " + id));
        return mapper.toDto(sessionEntity);
    }

    @Override
    public SessionResponseDto archiver(Long id) {
        SessionEntity sessionEntity = sessionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Session not found with id " + id));

        sessionEntity.setStatut("archived");
        SessionEntity archived = sessionDao.save(sessionEntity);
        return mapper.toDto(archived);
    }

    @Override
    public List<SessionResponseDto> findArchived() {
        return sessionDao.findAll().stream()
                .filter(session -> "archived".equals(session.getStatut()))
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Scheduled(cron = "0 0 0 * * ?") // Exécute tous les jours à minuit
    public void updateSessionStatus() {
        LocalDate now = LocalDate.now();
        List<SessionEntity> sessions = sessionDao.findAll();

        for (SessionEntity session : sessions) {
            LocalDate debut = LocalDate.parse(session.getDebut(), DateTimeFormatter.ISO_LOCAL_DATE);
            LocalDate fin = LocalDate.parse(session.getFin(), DateTimeFormatter.ISO_LOCAL_DATE);

            if (debut.isAfter(now)) {
                if (!"planifie".equals(session.getStatut())) {
                    session.setStatut("planifie");
                }
            } else if (fin.isBefore(now)) {
                if (!"termine".equals(session.getStatut())) {
                    session.setStatut("termine");
                }
            } else {
                if (!"actif".equals(session.getStatut())) {
                    session.setStatut("actif");
                }
            }

            sessionDao.save(session);
        }
    }

    @Override
    public Page<SessionResponseDto> findAll(String statut, LocalDate debutAfter, LocalDate finBefore, Pageable pageable) {
        Specification<SessionEntity> spec = Specification.where(null);

        if (statut != null && !statut.isEmpty()) {
            spec = spec.and(SessionSpecification.hasStatut(statut));
        }
        if (debutAfter != null) {
            spec = spec.and(SessionSpecification.hasDebutAfter(debutAfter));
        }
        if (finBefore != null) {
            spec = spec.and(SessionSpecification.hasFinBefore(finBefore));
        }

        Page<SessionEntity> page = sessionDao.findAll(spec, pageable);
        return page.map(mapper::toDto);
    }

    @Override
    public List<SessionResponseDto> findCurrentSessions() {
        return sessionDao.findAll().stream()
                .filter(session -> "actif".equalsIgnoreCase(session.getStatut())) // Vérifie uniquement si le statut est "actif"
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public void updateSessionMetrics(Long sessionId) {
        SessionEntity session = sessionDao.findById(sessionId)
                .orElseThrow(() -> new EntityNotFoundException("Session not found with id " + sessionId));

        int totalHours = 0;
        double totalPrice = 0.0;
        double totalExpenses = 0.0;
        int totalFormations = 0;

        // Check if the session has any associated instances
        if (session.getInstancesFormation() == null || session.getInstancesFormation().isEmpty()) {
            // Handle case where no instances are present
            session.setNbreTotalHeures(totalHours);
            session.setPrixTotalFormation(totalPrice);
            session.setSomDepenses(totalExpenses);
            session.setNbreTotalFormation(totalFormations);
            sessionDao.save(session);
            return; // Exit early since there's nothing to calculate
        }

        // Iterate through each InstanceFormationEntity to calculate metrics
        for (InstanceFormationEntity instance : session.getInstancesFormation()) {
            String statut = instance.getStatut();

            // Accumulate total expenses from all instances
            totalExpenses += instance.getSom_depenses(); // Use the correct method name

            // Skip archived instances
            if ("archivé".equals(statut)) {
                continue;
            }

            // Include non-canceled instances in the calculations
            if (!"annulé".equals(statut)) {
                totalHours += instance.getNbre_heures(); // Use the correct method name
                totalPrice += instance.getPrix(); // Use the correct method name
                totalFormations++;
            }
        }

        // Update the session metrics
        session.setNbreTotalHeures(totalHours);
        session.setPrixTotalFormation(totalPrice);
        session.setSomDepenses(totalExpenses);
        session.setNbreTotalFormation(totalFormations);

        // Save updated session
        sessionDao.save(session);
    }

}
