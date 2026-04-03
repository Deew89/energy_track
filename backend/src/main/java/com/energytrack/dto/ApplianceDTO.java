package com.energytrack.dto;

import com.energytrack.model.UsageCategory;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Data Transfer Object for creating and updating appliances.
 * Used for both request body deserialization and response serialization.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplianceDTO {

    private Long id;

    @NotBlank(message = "Appliance name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    private String name;

    @NotNull(message = "Category is required")
    private UsageCategory category;

    @NotNull(message = "Power consumption is required")
    @Min(value = 1, message = "Power must be at least 1 watt")
    @Max(value = 50000, message = "Power must not exceed 50,000 watts")
    private Integer powerWatts;

    @NotNull(message = "Usage hours are required")
    @DecimalMin(value = "0.1", message = "Usage hours must be at least 0.1")
    @DecimalMax(value = "24.0", message = "Usage hours cannot exceed 24")
    private Double usageHoursPerDay;

    /** Times per week (WEEKLY) or times per month (MONTHLY). Defaults to 1. */
    private Integer usageFrequency = 1;

    // Calculated fields (populated on response, null on request)
    private Double dailyCostGhs;
    private Double weeklyCostGhs;
    private Double monthlyCostGhs;
    private Double dailyKwh;
}
