package com.energytrack.controller;

import com.energytrack.model.AppSettings;
import com.energytrack.repository.AppSettingsRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * REST controller for app settings (electricity rate).
 * Base path: /api/settings
 */
@RestController
@RequestMapping("/api/settings")
@RequiredArgsConstructor
public class SettingsController {

    private final AppSettingsRepository appSettingsRepository;

    /**
     * GET /api/settings
     * Returns the current electricity rate per kWh.
     */
    @GetMapping
    public ResponseEntity<AppSettings> getSettings() {
        AppSettings settings = appSettingsRepository.findById(1)
                .orElseGet(() -> new AppSettings(1.50));
        return ResponseEntity.ok(settings);
    }

    /**
     * PUT /api/settings
     * Updates the electricity rate per kWh.
     * Body: { "ratePerKwh": 1.75 }
     */
    @PutMapping
    public ResponseEntity<AppSettings> updateSettings(@Valid @RequestBody AppSettings settings) {
        settings.setId(1); // Always update the singleton row
        AppSettings saved = appSettingsRepository.save(settings);
        return ResponseEntity.ok(saved);
    }
}
