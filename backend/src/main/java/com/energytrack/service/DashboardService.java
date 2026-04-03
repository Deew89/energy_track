package com.energytrack.service;

import com.energytrack.dto.ApplianceDTO;
import com.energytrack.dto.DashboardSummaryDTO;
import com.energytrack.model.Appliance;
import com.energytrack.repository.ApplianceRepository;
import com.energytrack.repository.AppSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Aggregates data for the dashboard summary endpoint.
 * Calculates total usage and cost across all appliances.
 */
@Service
@RequiredArgsConstructor
public class DashboardService {

    private final ApplianceRepository applianceRepository;
    private final AppSettingsRepository appSettingsRepository;
    private final ApplianceService applianceService;
    private final CostCalculationService costCalculationService;

    /**
     * Build the complete dashboard summary with totals and per-appliance costs.
     */
    public DashboardSummaryDTO getSummary() {
        double rate = appSettingsRepository.findById(1)
                .map(s -> s.getRatePerKwh())
                .orElse(1.50);

        List<Appliance> appliances = applianceRepository.findAllByOrderByCreatedAtDesc();

        // Enrich appliances with cost calculations
        List<ApplianceDTO> applianceDTOs = appliances.stream()
                .map(a -> applianceService.toDTO(a, rate))
                .toList();

        // Aggregate totals
        double totalDailyKwh = applianceDTOs.stream()
                .mapToDouble(a -> a.getDailyKwh() != null ? a.getDailyKwh() : 0)
                .sum();
        double totalDailyCost = applianceDTOs.stream()
                .mapToDouble(a -> a.getDailyCostGhs() != null ? a.getDailyCostGhs() : 0)
                .sum();

        return DashboardSummaryDTO.builder()
                .ratePerKwh(rate)
                .totalDailyKwh(round(totalDailyKwh))
                .totalWeeklyKwh(round(totalDailyKwh * 7))
                .totalMonthlyKwh(round(totalDailyKwh * 30))
                .totalDailyCostGhs(round(totalDailyCost))
                .totalWeeklyCostGhs(round(totalDailyCost * 7))
                .totalMonthlyCostGhs(round(totalDailyCost * 30))
                .totalAppliances(appliances.size())
                .appliances(applianceDTOs)
                .build();
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
