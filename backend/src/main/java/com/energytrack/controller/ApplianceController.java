package com.energytrack.controller;

import com.energytrack.dto.ApplianceDTO;
import com.energytrack.model.UsageCategory;
import com.energytrack.service.ApplianceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST controller for Appliance CRUD operations.
 * Base path: /api/appliances
 */
@RestController
@RequestMapping("/api/appliances")
@RequiredArgsConstructor
public class ApplianceController {

    private final ApplianceService applianceService;

    /** GET /api/appliances - List all appliances (optionally filtered by category) */
    @GetMapping
    public ResponseEntity<List<ApplianceDTO>> getAllAppliances(
            @RequestParam(required = false) UsageCategory category) {
        List<ApplianceDTO> result = (category != null)
                ? applianceService.getAppliancesByCategory(category)
                : applianceService.getAllAppliances();
        return ResponseEntity.ok(result);
    }

    /** GET /api/appliances/247 - Shortcut for always-on devices */
    @GetMapping("/247")
    public ResponseEntity<List<ApplianceDTO>> getAlwaysOnDevices() {
        return ResponseEntity.ok(applianceService.getAppliancesByCategory(UsageCategory.ALWAYS_ON));
    }

    /** GET /api/appliances/{id} - Get a single appliance */
    @GetMapping("/{id}")
    public ResponseEntity<ApplianceDTO> getAppliance(@PathVariable Long id) {
        return ResponseEntity.ok(applianceService.getAppliance(id));
    }

    /** POST /api/appliances - Create a new appliance */
    @PostMapping
    public ResponseEntity<ApplianceDTO> createAppliance(@Valid @RequestBody ApplianceDTO dto) {
        ApplianceDTO created = applianceService.createAppliance(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /** PUT /api/appliances/{id} - Update an existing appliance */
    @PutMapping("/{id}")
    public ResponseEntity<ApplianceDTO> updateAppliance(
            @PathVariable Long id,
            @Valid @RequestBody ApplianceDTO dto) {
        return ResponseEntity.ok(applianceService.updateAppliance(id, dto));
    }

    /** DELETE /api/appliances/{id} - Delete an appliance */
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteAppliance(@PathVariable Long id) {
        applianceService.deleteAppliance(id);
        return ResponseEntity.ok(Map.of("message", "Appliance deleted successfully"));
    }
}
