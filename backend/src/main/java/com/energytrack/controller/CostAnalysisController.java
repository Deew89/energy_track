package com.energytrack.controller;

import com.energytrack.dto.CostEstimateDTO;
import com.energytrack.service.CostAnalysisService;
import jakarta.validation.constraints.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller for the Cost Analysis page.
 * Base path: /api/cost-analysis
 */
@RestController
@RequestMapping("/api/cost-analysis")
@RequiredArgsConstructor
@Validated
public class CostAnalysisController {

    private final CostAnalysisService costAnalysisService;

    /**
     * GET /api/cost-analysis?powerWatts=1200&hoursPerDay=4
     * Returns estimated cost for a device with given power and usage hours.
     */
    @GetMapping
    public ResponseEntity<CostEstimateDTO> estimate(
            @RequestParam
            @NotNull(message = "powerWatts is required")
            @Min(value = 1, message = "powerWatts must be at least 1")
            @Max(value = 50000, message = "powerWatts is unrealistically high")
            Double powerWatts,

            @RequestParam
            @NotNull(message = "hoursPerDay is required")
            @DecimalMin(value = "0.1", message = "hoursPerDay must be at least 0.1")
            @DecimalMax(value = "24.0", message = "hoursPerDay cannot exceed 24")
            Double hoursPerDay) {

        return ResponseEntity.ok(costAnalysisService.estimate(powerWatts, hoursPerDay));
    }
}
