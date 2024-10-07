package com.example.formation.services.Impl;

import com.example.formation.dto.CreditRequestDto;
import com.example.formation.dto.CreditResponseDto;
import com.example.formation.mappers.CreditMapper;
import com.example.formation.models.CreditEntity;
import com.example.formation.dao.CreditDao;
import com.example.formation.dao.EnseignementDao;
import com.example.formation.models.EnseignementKey;
import com.example.formation.services.fascade.EnseignementService;
import com.example.formation.services.Impl.EnseignementServiceImpl;
import com.example.formation.models.EnseignementEntity;
import com.example.formation.services.fascade.CreditService;
import com.example.formation.specifications.CreditSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CreditServiceImpl implements CreditService {

    @Autowired
    private CreditDao creditRepository;
    @Autowired
    private EnseignementDao enseignementDao;
    @Autowired
    private CreditMapper creditMapper;
    @Autowired
    private EnseignementService enseignementService;
    @Autowired
    private EnseignementServiceImpl enseigimpl;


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

    @Override
    public void verserAvance(Long creditId, double montant) {
        CreditEntity credit = creditRepository.findById(creditId)
                .orElseThrow(() -> new RuntimeException("Crédit non trouvé"));
        credit.setAvance(credit.getAvance() + montant);

        // Sauvegarde des modifications
        creditRepository.save(credit);
    }

    @Override
    public boolean estPaye(EnseignementKey enseignementId) {
        EnseignementEntity enseignement = enseignementDao.findById(enseignementId)
                .orElseThrow(() -> new RuntimeException("Enseignement non trouvé"));

        double montantComplet = enseignementService.calculerMontantComplet(enseignementId);

        CreditEntity credit = creditRepository.findByEnseignement(enseignement)
                .orElseThrow(() -> new RuntimeException("Crédit non trouvé"));

        // Vérification si le formateur est totalement payé
        boolean estPaye = credit.getAvance() >= montantComplet;
        credit.setEstPaye(estPaye); // Met à jour l'état de paiement
        creditRepository.save(credit); // Enregistre les modifications

        return estPaye;
    }

    @Override
    public List<CreditResponseDto> filterCredits(String statut, String type, String startDate, String endDate, Double montantComplet) {
        Specification<CreditEntity> spec = Specification.where(CreditSpecification.hasStatut(statut))
                .and(CreditSpecification.hasType(type))
                .and(CreditSpecification.hasDateCreationBetween(startDate, endDate))
                .and(CreditSpecification.hasMontantComplet(montantComplet));

        List<CreditEntity> credits = creditRepository.findAll(spec);
        return credits.stream()
                .map(creditMapper::toDto) // Utilisation du mapper pour convertir chaque entité en DTO
                .collect(Collectors.toList());
    }

}