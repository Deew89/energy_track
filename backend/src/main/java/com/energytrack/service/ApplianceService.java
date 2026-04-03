package com.energytrack.service;

import com.energytrack.dto.ApplianceDTO;
import com.energytrack.model.Appliance;
import com.energytrack.model.UsageCategory;
import com.energytrack.repository.ApplianceRepository;
import com.energytrack.repository.AppSettingsRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service layer for all appliance CRUD operations.
 * Maps between Appliance entities and ApplianceDTOs,
 * enriching responses with cost calculations.
 */
@Service
@RequiredArgsConstructor
public class ApplianceService {

    private final ApplianceRepository applianceRepository;
    private final AppSettingsRepository appSettingsRepository;
    private final CostCalculationService costCalculationService;

    /** Returns all appliances enriched with cost data */
    public List<ApplianceDTO> getAllAppliances() {
        double rate = getCurrentRate();
        return applianceRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(a -> toDTO(a, rate))
                .toList();
    }

    /** Returns appliances filtered by category, enriched with cost data */
    public List<ApplianceDTO> getAppliancesByCategory(UsageCategory category) {
        double rate = getCurrentRate();
        return applianceRepository.findByCategory(category)
                .stream()
                .map(a -> toDTO(a, rate))
                .toList();
    }

    /** Returns single appliance by ID */
    public ApplianceDTO getAppliance(Long id) {
        double rate = getCurrentRate();
        Appliance appliance = applianceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appliance not found with id: " + id));
        return toDTO(appliance, rate);
    }

    /** Creates a new appliance */
    @Transactional
    public ApplianceDTO createAppliance(ApplianceDTO dto) {
        Appliance appliance = toEntity(dto);
        Appliance saved = applianceRepository.save(appliance);
        return toDTO(saved, getCurrentRate());
    }

    /** Updates an existing appliance */
    @Transactional
    public ApplianceDTO updateAppliance(Long id, ApplianceDTO dto) {
        Appliance existing = applianceRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Appliance not found with id: " + id));

        existing.setName(dto.getName());
        existing.setCategory(dto.getCategory());
        existing.setPowerWatts(dto.getPowerWatts());
        existing.setUsageHoursPerDay(dto.getUsageHoursPerDay());
        existing.setUsageFrequency(dto.getUsageFrequency() != null ? dto.getUsageFrequency() : 1);

        Appliance updated = applianceRepository.save(existing);
        return toDTO(updated, getCurrentRate());
    }

    /** Deletes an appliance by ID */
    @Transactional
    public void deleteAppliance(Long id) {
        if (!applianceRepository.existsById(id)) {
            throw new EntityNotFoundException("Appliance not found with id: " + id);
        }
        applianceRepository.deleteById(id);
    }

    // ── Private helpers ──────────────────────────────────────────────────────

    private double getCurrentRate() {
        return appSettingsRepository.findById(1)
                .map(s -> s.getRatePerKwh())
                .orElse(1.50);
    }

    /**
     * Convert entity → DTO and populate calculated cost fields.
     */
    public ApplianceDTO toDTO(Appliance a, double rate) {
        ApplianceDTO dto = new ApplianceDTO();
        dto.setId(a.getId());
        dto.setName(a.getName());
        dto.setCategory(a.getCategory());
        dto.setPowerWatts(a.getPowerWatts());
        dto.setUsageHoursPerDay(a.getUsageHoursPerDay());
        dto.setUsageFrequency(a.getUsageFrequency());
        dto.setDailyKwh(costCalculationService.calculateDailyKwh(a));
        dto.setDailyCostGhs(costCalculationService.calculateDailyCost(a, rate));
        dto.setWeeklyCostGhs(costCalculationService.calculateWeeklyCost(a, rate));
        dto.setMonthlyCostGhs(costCalculationService.calculateMonthlyCost(a, rate));
        return dto;
    }

    /** Convert DTO → entity (no cost fields needed) */
    private Appliance toEntity(ApplianceDTO dto) {
        Appliance a = new Appliance();
        a.setName(dto.getName());
        a.setCategory(dto.getCategory());
        a.setPowerWatts(dto.getPowerWatts());
        a.setUsageHoursPerDay(dto.getUsageHoursPerDay());
        a.setUsageFrequency(dto.getUsageFrequency() != null ? dto.getUsageFrequency() : 1);
        return a;
    }
}
