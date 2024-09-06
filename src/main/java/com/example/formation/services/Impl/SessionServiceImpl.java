package com.example.formation.services.Impl;

import com.example.formation.dao.SessionDao;
import com.example.formation.dto.SessionRequestDto;
import com.example.formation.dto.SessionResponseDto;
import com.example.formation.exceptions.EntityNotFoundException;
import com.example.formation.mappers.SessionMapper;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.models.SessionEntity;
import com.example.formation.services.fascade.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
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
        sessionDao.deleteById(id);
    }

    @Override
    public List<SessionResponseDto> findAll() {
        return sessionDao.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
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
                // La session commence après aujourd'hui
                if (!"planifie".equals(session.getStatut())) {
                    session.setStatut("planifie");
                }
            } else if (fin.isBefore(now)) {
                // La session se termine avant aujourd'hui
                if (!"termine".equals(session.getStatut())) {
                    session.setStatut("termine");
                }
            } else {
                // La session est active si elle est en cours
                if (!"actif".equals(session.getStatut())) {
                    session.setStatut("actif");
                }
            }

            sessionDao.save(session);
        }
    }

    @Override
    public List<SessionResponseDto> findByStatut(String statut) {
        return sessionDao.findByStatut(statut).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
    @Override
    public List<SessionResponseDto> findCurrentSessions() {
        LocalDate now = LocalDate.now();
        return sessionDao.findAll().stream()
                .filter(session -> {
                    LocalDate debut = LocalDate.parse(session.getDebut(), DateTimeFormatter.ISO_LOCAL_DATE);
                    LocalDate fin = LocalDate.parse(session.getFin(), DateTimeFormatter.ISO_LOCAL_DATE);
                    return !debut.isAfter(now) && !fin.isBefore(now);
                })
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

        for (InstanceFormationEntity instance : session.getInstancesFormation()) {
            String statut = instance.getStatut();

            // Toujours ajouter les dépenses
            totalExpenses += instance.getSom_depenses(); // Assuming `getDepenses` method exists

            if ("archivé".equals(statut)) {
                // Ignorer toutes les autres valeurs pour les instances archivées
                continue;
            } else if (!"annulé".equals(statut)) {
                // Pour les instances non annulées et non archivées, on calcule tout
                totalHours += instance.getNbre_heures(); // Assuming `getNbreHeures` method exists
                totalPrice += instance.getPrix(); // Assuming `getPrix` method exists
                totalFormations++; // Counting formations
            }
        }

        session.setNbreTotalHeures(totalHours);
        session.setPrixTotalFormation(totalPrice);
        session.setSomDepenses(totalExpenses);
        session.setNbreTotalFormation(totalFormations);

        sessionDao.save(session);
    }




}
