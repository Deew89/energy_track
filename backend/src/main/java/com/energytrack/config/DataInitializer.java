package com.energytrack.config;

import com.energytrack.model.AppSettings;
import com.energytrack.model.Appliance;
import com.energytrack.model.UsageCategory;
import com.energytrack.repository.AppSettingsRepository;
import com.energytrack.repository.ApplianceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Seeds default data on application startup if the database is empty.
 * Inserts the default electricity rate and a set of common household appliances.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AppSettingsRepository appSettingsRepository;
    private final ApplianceRepository applianceRepository;

    @Override
    public void run(String... args) {
        seedSettings();
        seedAppliances();
    }

    private void seedSettings() {
        if (appSettingsRepository.count() == 0) {
            appSettingsRepository.save(new AppSettings(1.50));
            log.info("✅ Default electricity rate set to GHS 1.50/kWh");
        }
    }

    private void seedAppliances() {
        if (applianceRepository.count() == 0) {
            log.info("🌱 Seeding default appliances...");
            applianceRepository.saveAll(java.util.List.of(
                // 24/7 Devices
                appliance("Refrigerator",      UsageCategory.ALWAYS_ON,  150, 24.0, 1),
                appliance("Wi-Fi Router",      UsageCategory.ALWAYS_ON,  15,  24.0, 1),
                appliance("Security Camera",   UsageCategory.ALWAYS_ON,  8,   24.0, 1),

                // Daily Devices
                appliance("Air Conditioner",   UsageCategory.DAILY,      1200, 4.0, 1),
                appliance("Phone Charger",     UsageCategory.DAILY,      15,   2.0, 1),
                appliance("LED TV",            UsageCategory.DAILY,      100,  3.0, 1),

                // Weekly Devices
                appliance("Washing Machine",   UsageCategory.WEEKLY,     500,  1.0, 1),
                appliance("Electric Iron",     UsageCategory.WEEKLY,     1000, 1.0, 2),

                // Monthly Devices
                appliance("Microwave",         UsageCategory.MONTHLY,    900,  0.5, 8)
            ));
            log.info("✅ Default appliances seeded successfully.");
        }
    }

    private Appliance appliance(String name, UsageCategory cat, int watts, double hours, int freq) {
        Appliance a = new Appliance();
        a.setName(name);
        a.setCategory(cat);
        a.setPowerWatts(watts);
        a.setUsageHoursPerDay(hours);
        a.setUsageFrequency(freq);
        return a;
    }
}
