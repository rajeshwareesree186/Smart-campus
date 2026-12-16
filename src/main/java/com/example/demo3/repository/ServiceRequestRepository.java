
package com.example.demo3.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo3.model.Priority;
import com.example.demo3.model.RequestStatus;
import com.example.demo3.model.ServiceRequest;

public interface ServiceRequestRepository
        extends JpaRepository<ServiceRequest, Long> {

    List<ServiceRequest> findByUser_UserId(Long userId);

    List<ServiceRequest> findByStatus(RequestStatus status);

    List<ServiceRequest> findByPriority(Priority priority);

    List<ServiceRequest> findByTechnician_UserId(Long technicianId);
}
