package com.rmr.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.rmr.model.entity.DailyAssignment;

public interface DailyAssignmentRepository extends JpaRepository<DailyAssignment, Long> {
    // Buscar si el vehículo tiene una asignación activa actualmente
    Optional<DailyAssignment> findByVehicleIdAndStatus(Long vehicleId, String status);

    // Buscar si el conductor tiene una asignación activa (un chofer no puede
    // manejar 2 carros a la vez)
    Optional<DailyAssignment> findByUserIdAndStatus(Long userId, String status);

    // Consulta personalizada para encontrar la asignación activa actual de un
    // vehículo
    // (Devuelve vacío si el vehículo está libre)
    @Query("SELECT da FROM DailyAssignment da WHERE da.vehicle.id = :vehicleId AND da.endTime IS NULL")
    Optional<DailyAssignment> findCurrentAssignment(@Param("vehicleId") Long vehicleId);
}
