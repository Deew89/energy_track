package com.energytrack.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Singleton settings table for the EnergyTrack application.
 * Stores the current electricity rate per kWh.
 *
 * Always one row with id = 1.
 */
@Entity
@Table(name = "app_settings")
@Data
@NoArgsConstructor
public class AppSettings {

    @Id
    private Integer id = 1; // Singleton — always ID = 1

    /**
     * Electricity rate in GHS per kWh.
     * Default: 1.50 (Ghana ECG rate).
     */
    @NotNull(message = "Rate per kWh is required")
    @DecimalMin(value = "0.01", message = "Rate must be positive")
    @Column(name = "rate_per_kwh", nullable = false)
    private Double ratePerKwh = 1.50;

    public AppSettings(Double ratePerKwh) {
        this.id = 1;
        this.ratePerKwh = ratePerKwh;
    }
}
