package com.rmr.repository;

import com.rmr.model.entity.VehicleCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehicleCategoryRepository extends JpaRepository<VehicleCategory, Integer> {
    Boolean existsByName(String name);

    // Buscar categoría por nombre (útil si el frontend envía "MOTO" en lugar del
    // ID)
    Optional<VehicleCategory> findByName(String name);
}
