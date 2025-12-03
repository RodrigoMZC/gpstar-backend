package com.rmr.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.rmr.model.entity.VehicleLocation;

@Repository
public interface LocationRepository extends JpaRepository<VehicleLocation, Long> {
    // Obtener todo el historial de ruta de un vehículo en un rango de fechas
    List<VehicleLocation> findByVehicleIdAndCapturedAtBetween(Long vehicleId, LocalDateTime start, LocalDateTime end);

    // Obtener LA ÚLTIMA ubicación reportada de un vehículo (Para el mapa en tiempo
    // real)
    @Query(value = "SELECT * FROM vehicle_locations WHERE vehicle_id = :vehicleId ORDER BY captured_at DESC LIMIT 1", nativeQuery = true)
    VehicleLocation findLastLocation(@Param("vehicleId") Long vehicleId);
}
