
package com.example.demo3.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo3.model.Asset;
import com.example.demo3.model.AssetStatus;
import com.example.demo3.model.Priority;
import com.example.demo3.model.RequestStatus;
import com.example.demo3.model.Role;
import com.example.demo3.model.ServiceRequest;
import com.example.demo3.model.User;
import com.example.demo3.repository.AssetRepository;
import com.example.demo3.repository.ServiceRequestRepository;
import com.example.demo3.repository.UserRepository;

@Service
public class ServiceRequestService {

    private final ServiceRequestRepository requestRepository;
    private final UserRepository userRepository;
    private final AssetRepository assetRepository;

    public ServiceRequestService(ServiceRequestRepository requestRepository,
                                 UserRepository userRepository,
                                 AssetRepository assetRepository) {
        this.requestRepository = requestRepository;
        this.userRepository = userRepository;
        this.assetRepository = assetRepository;
    }

    public ServiceRequest createRequest(ServiceRequest request) {

        Long userId = request.getUser().getUserId();
        Long assetId = request.getAsset().getAssetId();

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Asset asset = assetRepository.findById(assetId)
                .orElseThrow(() -> new RuntimeException("Asset not found"));

        if (asset.getAssetStatus() != AssetStatus.ACTIVE) {
            throw new RuntimeException("Cannot create request for inactive asset");
        }

        if (user.getRole() != Role.STUDENT &&
            user.getRole() != Role.FACULTY) {
            throw new RuntimeException("Only students and faculty can create requests");
        }

        request.setUser(user);
        request.setAsset(asset);
        request.setTechnician(null);
        request.setStatus(RequestStatus.OPEN);
        request.setCreatedAt(LocalDateTime.now());

        return requestRepository.save(request);
    }

    public List<ServiceRequest> getAllRequests() {
        return requestRepository.findAll();
    }

    public ServiceRequest getRequestById(Long id) {
        return requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
    }

    public ServiceRequest updateRequest(Long id, ServiceRequest request) {

        ServiceRequest existing = getRequestById(id);

        if (existing.getStatus() == RequestStatus.RESOLVED ||
            existing.getStatus() == RequestStatus.CLOSED) {
            throw new RuntimeException("Completed request cannot be edited");
        }

        existing.setTitle(request.getTitle());
        existing.setDescription(request.getDescription());
        existing.setPriority(request.getPriority());

        return requestRepository.save(existing);
    }

    public String deleteRequest(Long id) {
        ServiceRequest request = getRequestById(id);

        if (request.getStatus() == RequestStatus.CLOSED) {
            throw new RuntimeException("Cannot delete closed request");
        }

        requestRepository.delete(request);

        return "Request deleted successfully";
    }

    public List<ServiceRequest> getRequestsByUser(Long userId) {
        return requestRepository.findByUser_UserId(userId);
    }

    public List<ServiceRequest> getRequestsByStatus(RequestStatus status) {
        return requestRepository.findByStatus(status);
    }

    public List<ServiceRequest> getRequestsByPriority(Priority priority) {
        return requestRepository.findByPriority(priority);
    }

    public List<ServiceRequest> getAssignedRequests(Long technicianId) {
        return requestRepository.findByTechnician_UserId(technicianId);
    }

    public ServiceRequest assignTechnician(Long requestId,
                                           Long technicianId) {

        ServiceRequest request = getRequestById(requestId);

        User technician = userRepository.findById(technicianId)
                .orElseThrow(() -> new RuntimeException("Technician not found"));

        if (technician.getRole() != Role.TECHNICIAN) {
            throw new RuntimeException("Selected user is not a technician");
        }

        if (request.getStatus() != RequestStatus.OPEN) {
            throw new RuntimeException("Only open requests can be assigned");
        }

        request.setTechnician(technician);
        request.setStatus(RequestStatus.ASSIGNED);

        return requestRepository.save(request);
    }

    public ServiceRequest updateStatus(Long requestId,
                                        RequestStatus newStatus,
                                        Long technicianId,
                                        boolean admin) {

        ServiceRequest request = getRequestById(requestId);

        if (!admin) {
            if (request.getTechnician() == null ||
                !request.getTechnician().getUserId().equals(technicianId)) {
                throw new RuntimeException("You are not assigned to this request");
            }
        }

        RequestStatus oldStatus = request.getStatus();

        boolean valid =
                (oldStatus == RequestStatus.OPEN &&
                 newStatus == RequestStatus.ASSIGNED) ||

                (oldStatus == RequestStatus.ASSIGNED &&
                 newStatus == RequestStatus.IN_PROGRESS) ||

                (oldStatus == RequestStatus.IN_PROGRESS &&
                 newStatus == RequestStatus.RESOLVED) ||

                (oldStatus == RequestStatus.RESOLVED &&
                 newStatus == RequestStatus.CLOSED);

        if (!valid) {
            throw new RuntimeException("Invalid request status transition");
        }

        if (newStatus == RequestStatus.ASSIGNED && !admin) {
            throw new RuntimeException("Only admin can assign requests");
        }

        request.setStatus(newStatus);

        if (newStatus == RequestStatus.RESOLVED) {
            request.setResolvedAt(LocalDateTime.now());
        }

        return requestRepository.save(request);
    }
}
