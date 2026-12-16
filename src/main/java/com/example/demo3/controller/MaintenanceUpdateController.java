
package com.example.demo3.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.demo3.model.MaintenanceUpdate;
import com.example.demo3.service.MaintenanceUpdateService;

@RestController
@RequestMapping("/api/maintenance-updates")
@CrossOrigin(origins = "*")
public class MaintenanceUpdateController {

    private final MaintenanceUpdateService updateService;

    public MaintenanceUpdateController(MaintenanceUpdateService updateService) {
        this.updateService = updateService;
    }

    @PostMapping
    public MaintenanceUpdate addUpdate(@RequestBody MaintenanceUpdate update) {
        return updateService.addUpdate(update);
    }

    @GetMapping
    public List<MaintenanceUpdate> getAllUpdates() {
        return updateService.getAllUpdates();
    }

    @GetMapping("/{id}")
    public MaintenanceUpdate getUpdateById(@PathVariable Long id) {
        return updateService.getUpdateById(id);
    }

    @PutMapping("/{id}")
    public MaintenanceUpdate updateUpdate(
            @PathVariable Long id,
            @RequestBody MaintenanceUpdate update) {
        return updateService.updateUpdate(id, update);
    }

    @DeleteMapping("/{id}")
    public String deleteUpdate(@PathVariable Long id) {
        return updateService.deleteUpdate(id);
    }

    @GetMapping("/request/{requestId}")
    public List<MaintenanceUpdate> getUpdatesByRequest(@PathVariable Long requestId) {
        return updateService.getUpdatesByRequest(requestId);
    }
}
