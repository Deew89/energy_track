package com.energytrack.service;

import com.energytrack.dto.CostEstimateDTO;
import com.energytrack.repository.AppSettingsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Service for the Cost Analysis page.
 * Estimates cost for a hypothetical appliance and generates recommendations.
 */
@Service
@RequiredArgsConstructor
public class CostAnalysisService {

    private final AppSettingsRepository appSettingsRepository;
    private final CostCalculationService costCalculationService;

    /**
     * Estimate cost for a new device given its power and usage hours,
     * and generate energy-saving recommendations.
     *
     * @param powerWatts     device wattage
     * @param hoursPerDay    expected daily usage hours
     * @return CostEstimateDTO with daily/weekly/monthly cost and recommendations
     */
    public CostEstimateDTO estimate(double powerWatts, double hoursPerDay) {
        double rate = appSettingsRepository.findById(1)
                .map(s -> s.getRatePerKwh())
                .orElse(1.50);

        double dailyKwh    = costCalculationService.calculateCustomDailyKwh(powerWatts, hoursPerDay);
        double dailyCost   = costCalculationService.calculateCustomDailyCost(powerWatts, hoursPerDay, rate);
        double weeklyCost  = round(dailyCost * 7);
        double monthlyCost = round(dailyCost * 30);

        List<String> recommendations = generateRecommendations(powerWatts, hoursPerDay, dailyCost);

        return CostEstimateDTO.builder()
                .powerWatts(powerWatts)
                .usageHoursPerDay(hoursPerDay)
                .ratePerKwh(rate)
                .dailyKwh(dailyKwh)
                .weeklyKwh(round(dailyKwh * 7))
                .monthlyKwh(round(dailyKwh * 30))
                .dailyCostGhs(dailyCost)
                .weeklyCostGhs(weeklyCost)
                .monthlyCostGhs(monthlyCost)
                .recommendations(recommendations)
                .build();
    }

    /**
     * Generate context-aware energy-saving recommendations.
     */
    private List<String> generateRecommendations(double watts, double hoursPerDay, double dailyCost) {
        List<String> tips = new ArrayList<>();

        if (watts >= 2000) {
            tips.add("⚡ This is a high-power device. Consider using it during off-peak hours to reduce strain.");
            tips.add("🌡️ For ACs and heaters, set an optimal temperature (24°C) to reduce energy use by up to 20%.");
        } else if (watts >= 1000) {
            tips.add("💡 Consider limiting usage to essential periods to reduce your monthly bill.");
            tips.add("🔌 Unplug when not in use — standby power can add 5–10% to your electricity bill.");
        } else if (watts >= 500) {
            tips.add("✅ Moderate power device. Ensure usage hours are limited when not needed.");
            tips.add("💡 Switching to an energy-efficient model could save GHS " +
                     String.format("%.2f", dailyCost * 0.3 * 30) + " per month.");
        } else {
            tips.add("✅ Low-power device — very energy efficient!");
            tips.add("🌿 Great choice for your energy budget. Keep tracking other devices too.");
        }

        if (hoursPerDay >= 20) {
            tips.add("⏰ Running this device nearly 24/7 is very costly. Consider a timer or smart plug.");
        } else if (hoursPerDay >= 8) {
            tips.add("⏳ Try reducing usage by 1–2 hours per day to save GHS " +
                     String.format("%.2f", (dailyCost / hoursPerDay) * 1.5 * 30) + " per month.");
        }

        if (dailyCost > 5.0) {
            tips.add("⚠️ Daily cost exceeds GHS 5. This device alone could account for a large portion of your monthly bill.");
        }

        return tips;
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
