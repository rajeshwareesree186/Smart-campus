
package com.example.demo3.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo3.model.Priority;
import com.example.demo3.model.RequestStatus;
import com.example.demo3.model.ServiceRequest;
import com.example.demo3.service.ServiceRequestService;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin(origins = "*")
public class RequestController {

    private final ServiceRequestService requestService;

    public RequestController(ServiceRequestService requestService) {
        this.requestService = requestService;
    }

    @PostMapping
    public ServiceRequest createRequest(@RequestBody ServiceRequest request) {
        return requestService.createRequest(request);
    }

    @GetMapping
    public List<ServiceRequest> getAllRequests() {
        return requestService.getAllRequests();
    }

    @GetMapping("/{id}")
    public ServiceRequest getRequestById(@PathVariable Long id) {
        return requestService.getRequestById(id);
    }

    @PutMapping("/{id}")
    public ServiceRequest updateRequest(@PathVariable Long id,
                                        @RequestBody ServiceRequest request) {
        return requestService.updateRequest(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteRequest(@PathVariable Long id) {
        return requestService.deleteRequest(id);
    }

    @GetMapping("/user/{userId}")
    public List<ServiceRequest> getRequestsByUser(@PathVariable Long userId) {
        return requestService.getRequestsByUser(userId);
    }

    @GetMapping("/status/{status}")
    public List<ServiceRequest> getRequestsByStatus(
            @PathVariable RequestStatus status) {
        return requestService.getRequestsByStatus(status);
    }

    @GetMapping("/priority/{priority}")
    public List<ServiceRequest> getRequestsByPriority(
            @PathVariable Priority priority) {
        return requestService.getRequestsByPriority(priority);
    }

    @GetMapping("/technician/{technicianId}")
    public List<ServiceRequest> getAssignedRequests(
            @PathVariable Long technicianId) {
        return requestService.getAssignedRequests(technicianId);
    }

    @PutMapping("/{id}/assign/{technicianId}")
    public ServiceRequest assignTechnician(
            @PathVariable Long id,
            @PathVariable Long technicianId) {

        return requestService.assignTechnician(id, technicianId);
    }

    @PutMapping("/{id}/status/{status}")
    public ServiceRequest updateStatus(
            @PathVariable Long id,
            @PathVariable RequestStatus status,
            @RequestParam Long technicianId) {

        return requestService.updateStatus(
                id, status, technicianId, false);
    }
}
