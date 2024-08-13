package com.example.formation.listeners;

import com.example.formation.models.InscriptionEntity;
import com.example.formation.models.TrancheEntity;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.formation.dao.InscriptionDao;

@Component
public class TrancheEntityListener {

    @Autowired
    private InscriptionDao inscriptionDao;

    @PostPersist
    @PostUpdate
    @PostRemove
    public void updateMontantComplet(TrancheEntity tranche) {
        InscriptionEntity inscription = tranche.getInscription();

        if (inscription != null) {
            double sommeTranches = inscription.getTranches().stream()
                    .mapToDouble(TrancheEntity::getValeur)
                    .sum();

            inscription.setSom_tranches(sommeTranches);

            // Mettre à jour montantComplet en fonction de la somme des tranches et du prix de la formation
            boolean montantComplet = sommeTranches >= inscription.getInstanceFormation().getPrix();
            inscription.setMontantComplet(montantComplet);

            inscriptionDao.save(inscription); // Sauvegarder les modifications
        }
    }
}
