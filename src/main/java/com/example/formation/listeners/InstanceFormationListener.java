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

    // This method is called after an InstanceFormationEntity is created
    @PostPersist
    public void onInstanceCreated(InstanceFormationEntity instance) {
        updateSessionMetrics(instance);
    }

    // This method is called after an InstanceFormationEntity is updated
    @PostUpdate
    public void onInstanceUpdated(InstanceFormationEntity instance) {
        updateSessionMetrics(instance);
    }

    // This method is called after an InstanceFormationEntity is removed
    @PostRemove
    public void onInstanceRemoved(InstanceFormationEntity instance) {
        updateSessionMetrics(instance);
    }

    // Method to update session metrics
    private void updateSessionMetrics(InstanceFormationEntity instance) {
        if (instance.getSession() != null) {
            Long sessionId = instance.getSession().getId(); // Get the session ID
            sessionService.updateSessionMetrics(sessionId); // Call the session service to update metrics
        }
    }
}
