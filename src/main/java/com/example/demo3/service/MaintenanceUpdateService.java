package com.example.demo3.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo3.model.MaintenanceUpdate;
import com.example.demo3.repository.MaintenanceUpdateRepository;
import com.example.demo3.repository.ServiceRequestRepository;
import com.example.demo3.repository.UserRepository;

@Service
public class MaintenanceUpdateService {

    private final MaintenanceUpdateRepository updateRepository;
    private final ServiceRequestRepository requestRepository;
    private final UserRepository userRepository;

    public MaintenanceUpdateService(MaintenanceUpdateRepository updateRepository,
                                    ServiceRequestRepository requestRepository,
                                    UserRepository userRepository) {
        this.updateRepository = updateRepository;
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
    }

    public MaintenanceUpdate addUpdate(MaintenanceUpdate update) {
        if (update.getServiceRequest() != null) {
            Long requestId = update.getServiceRequest().getRequestId();
            update.setServiceRequest(requestRepository.findById(requestId)
                    .orElseThrow(() -> new RuntimeException("Request not found")));
        }

        if (update.getTechnician() != null) {
            Long technicianId = update.getTechnician().getUserId();
            update.setTechnician(userRepository.findById(technicianId)
                    .orElseThrow(() -> new RuntimeException("Technician not found")));
        }

        update.setUpdatedAt(LocalDateTime.now());
        return updateRepository.save(update);
    }

    public List<MaintenanceUpdate> getAllUpdates() {
        return updateRepository.findAll();
    }

    public MaintenanceUpdate getUpdateById(Long id) {
        return updateRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Maintenance update not found"));
    }

    public MaintenanceUpdate updateUpdate(Long id, MaintenanceUpdate update) {
        MaintenanceUpdate existing = getUpdateById(id);
        existing.setUpdateDescription(update.getUpdateDescription());
        existing.setUpdatedStatus(update.getUpdatedStatus());

        if (update.getServiceRequest() != null) {
            Long requestId = update.getServiceRequest().getRequestId();
            existing.setServiceRequest(requestRepository.findById(requestId)
                    .orElseThrow(() -> new RuntimeException("Request not found")));
        }

        if (update.getTechnician() != null) {
            Long technicianId = update.getTechnician().getUserId();
            existing.setTechnician(userRepository.findById(technicianId)
                    .orElseThrow(() -> new RuntimeException("Technician not found")));
        }

        existing.setUpdatedAt(LocalDateTime.now());
        return updateRepository.save(existing);
    }

    public String deleteUpdate(Long id) {
        MaintenanceUpdate update = getUpdateById(id);
        updateRepository.delete(update);
        return "Maintenance update deleted successfully";
    }

    public List<MaintenanceUpdate> getUpdatesByRequest(Long requestId) {
        return updateRepository
                .findByServiceRequest_RequestIdOrderByUpdatedAtDesc(requestId);
    }
}
