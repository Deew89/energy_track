package com.energytrack.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Summary DTO returned by the /api/dashboard/summary endpoint.
 * Aggregates total usage and cost across all appliances.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DashboardSummaryDTO {

    /** Current electricity rate (GHS per kWh) */
    private Double ratePerKwh;

    // --- Total Usage Stats ---
    private Double totalDailyKwh;
    private Double totalWeeklyKwh;
    private Double totalMonthlyKwh;

    // --- Total Cost Stats ---
    private Double totalDailyCostGhs;
    private Double totalWeeklyCostGhs;
    private Double totalMonthlyCostGhs;

    /** Total number of tracked appliances */
    private Integer totalAppliances;

    /** Appliances grouped/enriched with cost calculations */
    private List<ApplianceDTO> appliances;
}
