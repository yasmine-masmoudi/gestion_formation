package com.example.formation.services.Impl;

import com.example.formation.dto.CreditRequestDto;
import com.example.formation.dto.CreditResponseDto;
import com.example.formation.mappers.CreditMapper;
import com.example.formation.models.CreditEntity;
import com.example.formation.dao.CreditDao;
import com.example.formation.services.fascade.CreditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CreditServiceImpl implements CreditService {

    @Autowired
    private CreditDao creditRepository;

    @Autowired
    private CreditMapper creditMapper;

    @Override
    public CreditResponseDto createCredit(CreditRequestDto creditRequestDto) {
        CreditEntity creditEntity = creditMapper.toEntity(creditRequestDto);
        creditEntity = creditRepository.save(creditEntity);
        return creditMapper.toDto(creditEntity);
    }

    @Override
    public CreditResponseDto archiveCredit(Long creditId) {
        Optional<CreditEntity> creditEntityOpt = creditRepository.findById(creditId);
        if (creditEntityOpt.isPresent()) {
            CreditEntity creditEntity = creditEntityOpt.get();
            creditEntity.setStatut("archivé");
            creditEntity = creditRepository.save(creditEntity);
            return creditMapper.toDto(creditEntity);
        } else {
            throw new RuntimeException("Credit not found with id: " + creditId);
        }
    }

    @Override
    public CreditResponseDto updateCredit(Long creditId, CreditRequestDto creditRequestDto) {
        Optional<CreditEntity> creditEntityOpt = creditRepository.findById(creditId);
        if (creditEntityOpt.isPresent()) {
            CreditEntity creditEntity = creditEntityOpt.get();
            creditMapper.updateEntityFromDto(creditRequestDto, creditEntity);
            creditEntity = creditRepository.save(creditEntity);
            return creditMapper.toDto(creditEntity);
        } else {
            throw new RuntimeException("Credit not found with id: " + creditId);
        }
    }

    @Override
    public List<CreditResponseDto> getCreditsByFormateur(Long formateurId) {
        List<CreditEntity> creditEntities = creditRepository.findByEnseignement_Formateur_Id(formateurId);
        return creditEntities.stream().map(creditMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public void deleteCredit(Long creditId) {
        creditRepository.deleteById(creditId);
    }

    @Override
    public List<CreditResponseDto> findAllCredits() {
        return creditRepository.findAll().stream()
                .map(creditMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CreditResponseDto> getArchivedCredits() {
        List<CreditEntity> archivedCredits = creditRepository.findByStatut("archivé");
        return archivedCredits.stream()
                .map(creditMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CreditResponseDto findCreditById(Long creditId) {
        CreditEntity creditEntity = creditRepository.findById(creditId).orElseThrow(() -> new RuntimeException("Credit not found"));
        return creditMapper.toDto(creditEntity);
    }
}