package com.energytrack.service;

import com.energytrack.model.Appliance;
import com.energytrack.model.UsageCategory;
import org.springframework.stereotype.Service;

/**
 * Core calculation service for electricity cost and usage.
 *
 * Formulas:
 *   kW            = powerWatts / 1000.0
 *   effectiveHrs  = hours per day equivalent for the usage pattern
 *   daily kWh     = kW × effectiveHrs
 *   daily cost    = daily kWh × ratePerKwh
 *   weekly cost   = daily cost × 7
 *   monthly cost  = daily cost × 30
 */
@Service
public class CostCalculationService {

    /**
     * Calculate the effective hours per day for an appliance
     * based on its category and usage frequency.
     */
    public double getEffectiveHoursPerDay(Appliance appliance) {
        return switch (appliance.getCategory()) {
            case ALWAYS_ON -> 24.0;
            case DAILY     -> appliance.getUsageHoursPerDay();
            case WEEKLY    -> (appliance.getUsageHoursPerDay() * appliance.getUsageFrequency()) / 7.0;
            case MONTHLY   -> (appliance.getUsageHoursPerDay() * appliance.getUsageFrequency()) / 30.0;
        };
    }

    /**
     * Daily energy consumption in kWh.
     */
    public double calculateDailyKwh(Appliance appliance) {
        double kw = appliance.getPowerWatts() / 1000.0;
        return round(kw * getEffectiveHoursPerDay(appliance));
    }

    /**
     * Daily cost in GHS.
     */
    public double calculateDailyCost(Appliance appliance, double ratePerKwh) {
        return round(calculateDailyKwh(appliance) * ratePerKwh);
    }

    /**
     * Weekly cost in GHS.
     */
    public double calculateWeeklyCost(Appliance appliance, double ratePerKwh) {
        return round(calculateDailyCost(appliance, ratePerKwh) * 7);
    }

    /**
     * Monthly cost in GHS (30-day approximation).
     */
    public double calculateMonthlyCost(Appliance appliance, double ratePerKwh) {
        return round(calculateDailyCost(appliance, ratePerKwh) * 30);
    }

    /**
     * Custom estimate for any wattage and usage hours (used by Cost Analysis page).
     */
    public double calculateCustomDailyCost(double powerWatts, double hoursPerDay, double ratePerKwh) {
        double kw = powerWatts / 1000.0;
        return round(kw * hoursPerDay * ratePerKwh);
    }

    public double calculateCustomDailyKwh(double powerWatts, double hoursPerDay) {
        return round((powerWatts / 1000.0) * hoursPerDay);
    }

    /** Round to 2 decimal places */
    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
