package com.energytrack.repository;

import com.energytrack.model.AppSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for the singleton app settings row.
 */
@Repository
public interface AppSettingsRepository extends JpaRepository<AppSettings, Integer> {
    // Inherited findById(1), save() are sufficient
}
