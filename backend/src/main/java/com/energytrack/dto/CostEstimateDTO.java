package com.energytrack.dto;

import lombok.Data;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO returned by /api/cost-analysis
 * Shows estimated cost for a hypothetical appliance usage scenario.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CostEstimateDTO {

    private Double powerWatts;
    private Double usageHoursPerDay;
    private Double ratePerKwh;

    private Double dailyKwh;
    private Double weeklyKwh;
    private Double monthlyKwh;

    private Double dailyCostGhs;
    private Double weeklyCostGhs;
    private Double monthlyCostGhs;

    /** Energy-saving recommendations based on wattage */
    private List<String> recommendations;
}
