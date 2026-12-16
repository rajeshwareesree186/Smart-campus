
package com.example.demo3.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo3.model.MaintenanceUpdate;

public interface MaintenanceUpdateRepository
        extends JpaRepository<MaintenanceUpdate, Long> {

    List<MaintenanceUpdate>
    findByServiceRequest_RequestIdOrderByUpdatedAtDesc(Long requestId);
}
