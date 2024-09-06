package com.example.formation.listeners;

import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.services.fascade.SessionService;
import jakarta.persistence.PostPersist;
import jakarta.persistence.PostRemove;
import jakarta.persistence.PostUpdate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InstanceFormationListener {

    @Autowired
    private SessionService sessionService;

    @PostPersist
    @PostUpdate
    @PostRemove
    public void onInstanceChanged(InstanceFormationEntity instance) {
        Long sessionId = instance.getSession().getId();  // Récupère l'ID de la session associée
        sessionService.updateSessionMetrics(sessionId);  // Appelle la méthode pour mettre à jour les métriques de la session
    }
}
