package com.rmr.service.impl;

import com.rmr.exception.ResourceNotFoundException;
import com.rmr.model.dto.request.LocationUpdateRequest;
import com.rmr.model.entity.DailyAssignment;
import com.rmr.model.entity.VehicleLocation;
import com.rmr.repository.DailyAssignmentRepository;
import com.rmr.repository.LocationRepository;
import com.rmr.repository.VehicleRepository;
import com.rmr.service.LocationService;
import com.rmr.utils.GeometryUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LocationServiceImpl  implements LocationService {
    private final LocationRepository locationRepository;
    private final VehicleRepository vehicleRepository;
    private final DailyAssignmentRepository assignmentRepository;

    @Override
    public void saveLocation(Long vehicleId, LocationUpdateRequest request) {
        // Verificar que el vehículo exista
        if (!vehicleRepository.existsById(vehicleId)) {
            throw new ResourceNotFoundException("Vehículo no existe: " + vehicleId);
        }

        // (Opcional) Buscar si hay una asignación activa para vincular quién maneja
        DailyAssignment activeAssignment = assignmentRepository
                .findCurrentAssignment(vehicleId)
                .orElse(null);

        VehicleLocation location = VehicleLocation.builder()
                .vehicleId(vehicleId)
                .assignmentId(activeAssignment != null ? activeAssignment.getId() : null)
                // CONVERSIÓN MÁGICA DE LAT/LON A GEOMETRY
                .location(GeometryUtil.createPoint(request.getLongitude(), request.getLatitude()))
                .speed(request.getSpeed() != null ? BigDecimal.valueOf(request.getSpeed()) : null)
                .heading(request.getHeading() != null ? BigDecimal.valueOf(request.getHeading()) : null)
                .capturedAt(LocalDateTime.now())
                .build();

        locationRepository.save(location);
    }

    @Override
    public VehicleLocation getLastLocation(Long vehicleId) {
        return locationRepository.findLastLocation(vehicleId);
    }
}
