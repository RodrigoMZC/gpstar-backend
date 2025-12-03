package com.rmr.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

import com.rmr.model.entity.Vehicle;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    // Buscar vehículo por placa (Validación única)
    Optional<Vehicle> findByLicensePlate(String licensePlate);

    // Buscar por número de serie (VIN)
    Optional<Vehicle> findByVin(String vin);

    // Listar vehículos por estado (AVAILABLE, IN_USE, MAINTENANCE)
    List<Vehicle> findByCurrentStatus(String currentStatus);

    // Verificar existencia rápida (devuelve true/false)
    boolean existsByLicensePlate(String licensePlate);
}
