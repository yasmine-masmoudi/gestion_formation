package com.example.formation.services.Impl;

import com.example.formation.dao.SessionDao;
import com.example.formation.dto.SessionRequestDto;
import com.example.formation.dto.SessionResponseDto;
import com.example.formation.exceptions.EntityNotFoundException;
import com.example.formation.mappers.SessionMapper;
import com.example.formation.models.SessionEntity;
import com.example.formation.services.fascade.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
