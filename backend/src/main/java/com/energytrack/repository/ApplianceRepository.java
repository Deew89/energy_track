package com.energytrack.repository;

import com.energytrack.model.Appliance;
import com.energytrack.model.UsageCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for Appliance CRUD operations.
 * Spring Data JPA auto-generates the implementation.
 */
@Repository
public interface ApplianceRepository extends JpaRepository<Appliance, Long> {

    /** Find all appliances belonging to a specific usage category */
    List<Appliance> findByCategory(UsageCategory category);

    /** Check if an appliance with the same name already exists */
    boolean existsByNameIgnoreCase(String name);

    /** Find appliances ordered by creation date (newest first) */
    List<Appliance> findAllByOrderByCreatedAtDesc();
}
