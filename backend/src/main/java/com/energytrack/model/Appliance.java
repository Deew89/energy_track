package com.energytrack.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

/**
 * Represents a household appliance tracked in EnergyTrack.
 *
 * Cost formula:
 *   Daily Cost = (powerWatts / 1000.0) × effectiveHoursPerDay × ratePerKwh
 *
 * effectiveHoursPerDay:
 *   ALWAYS_ON → 24
 *   DAILY     → usageHoursPerDay
 *   WEEKLY    → (usageHoursPerDay × usageFrequency) / 7
 *   MONTHLY   → (usageHoursPerDay × usageFrequency) / 30
 */
@Entity
@Table(name = "appliances")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appliance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Display name of the appliance (e.g., "Air Conditioner") */
    @NotBlank(message = "Appliance name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    @Column(nullable = false, length = 100)
    private String name;

    /** Usage pattern category */
    @NotNull(message = "Category is required")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private UsageCategory category;

    /** Power consumption in watts (e.g., 1200 for a 1.2kW AC) */
    @NotNull(message = "Power consumption is required")
    @Min(value = 1, message = "Power must be at least 1 watt")
    @Max(value = 50000, message = "Power must be realistic (max 50,000 watts)")
    @Column(name = "power_watts", nullable = false)
    private Integer powerWatts;

    /**
     * Average hours of use per session/day.
     * For ALWAYS_ON: ignored (treated as 24hrs).
     */
    @NotNull(message = "Usage hours are required")
    @DecimalMin(value = "0.1", message = "Usage hours must be at least 0.1")
    @DecimalMax(value = "24.0", message = "Usage hours cannot exceed 24")
    @Column(name = "usage_hours_per_day", nullable = false)
    private Double usageHoursPerDay;

    /**
     * How many times per week (WEEKLY) or per month (MONTHLY) the device is used.
     * For ALWAYS_ON and DAILY: this defaults to 1 and is not used in calculations.
     */
    @Column(name = "usage_frequency")
    private Integer usageFrequency = 1;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
}
