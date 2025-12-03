package com.rmr.service.impl;

import com.rmr.exception.ResourceNotFoundException;
import com.rmr.model.dto.request.CreateAssignmentRequest;
import com.rmr.model.entity.DailyAssignment;
import com.rmr.model.entity.User;
import com.rmr.model.entity.Vehicle;
import com.rmr.model.entity.VehicleLocation;
import com.rmr.repository.DailyAssignmentRepository;
import com.rmr.repository.LocationRepository;
import com.rmr.repository.UserRepository;
import com.rmr.repository.VehicleRepository;
import com.rmr.service.AssignmentService;
import com.rmr.utils.GeometryUtil;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {
    private final DailyAssignmentRepository assignmentRepository;
    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;
    private final LocationRepository locationRepository; // NUEVO: Inyectamos el repo de ubicación

    // Coordenadas del Estacionamiento (Tec Laguna)
    private static final double PARKING_LAT = 25.5336;
    private static final double PARKING_LON = -103.4338;

    @Override
    @Transactional // Importante: Si algo falla, revierte todo
    public DailyAssignment createAssignment(CreateAssignmentRequest request) {
        // 1. Validar existencia
        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado"));
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        // 2. Regla de Negocio: Vehículo ocupado?
        if (assignmentRepository.findByVehicleIdAndStatus(vehicle.getId(), "ACTIVE").isPresent()) {
            throw new RuntimeException("Este vehículo ya tiene una asignación activa.");
        }

        // 3. Regla de Negocio: Chofer ocupado?
        if (assignmentRepository.findByUserIdAndStatus(user.getId(), "ACTIVE").isPresent()) {
            throw new RuntimeException("Este conductor ya tiene un vehículo asignado.");
        }

        // 4. Crear Asignación
        DailyAssignment assignment = DailyAssignment.builder()
                .vehicle(vehicle)
                .user(user)
                .assignedDate(request.getAssignedDate() != null ? request.getAssignedDate() : LocalDate.now())
                .startTime(LocalDateTime.now())
                .startOdometer(request.getStartOdometer())
                .status("ACTIVE")
                .notes(request.getNotes())
                .build();

        // Guardamos la asignación primero
        DailyAssignment savedAssignment = assignmentRepository.save(assignment);

        // 5. Actualizar estado del vehículo
        vehicle.setCurrentStatus("IN_USE");
        vehicleRepository.save(vehicle);

        // 6. NUEVO: Inicializar ubicación en el "Estacionamiento"
        initializeVehicleLocation(vehicle, savedAssignment);

        return savedAssignment;
    }

    @Override
    @Transactional
    public DailyAssignment endAssignment(Long assignmentId, Double endOdometer) {
        DailyAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Asignación no encontrada"));

        if (!"ACTIVE".equals(assignment.getStatus())) {
            throw new RuntimeException("Esta asignación ya está finalizada.");
        }

        // Finalizar
        assignment.setEndTime(LocalDateTime.now());
        assignment.setEndOdometer(BigDecimal.valueOf(endOdometer));
        assignment.setStatus("COMPLETED");

        // Liberar vehículo
        Vehicle vehicle = assignment.getVehicle();
        vehicle.setCurrentStatus("AVAILABLE");
        vehicleRepository.save(vehicle);

        return assignmentRepository.save(assignment);
    }

    @Override
    public DailyAssignment getActiveAssignment(Long vehicleId) {
        return assignmentRepository.findCurrentAssignment(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("No hay asignación activa para este vehículo"));
    }

    // Método auxiliar privado para crear la ubicación inicial
    private void initializeVehicleLocation(Vehicle vehicle, DailyAssignment assignment) {
        VehicleLocation initialLocation = VehicleLocation.builder()
                .vehicleId(vehicle.getId())
                .assignmentId(assignment.getId())
                // Importante: GeometryUtil espera (longitud, latitud)
                .location(GeometryUtil.createPoint(PARKING_LON, PARKING_LAT))
                .capturedAt(LocalDateTime.now())
                .speed(BigDecimal.ZERO) // Velocidad 0 porque está estacionado
                .heading(BigDecimal.ZERO)
                .build();

        locationRepository.save(initialLocation);
    }
}
