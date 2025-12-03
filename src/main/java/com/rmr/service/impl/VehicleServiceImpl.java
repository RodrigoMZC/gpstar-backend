package com.rmr.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.rmr.exception.ResourceNotFoundException;
import com.rmr.model.dto.request.CreateVehicleRequest;
import com.rmr.model.dto.response.VehicleDetailResponse;
import com.rmr.model.entity.Vehicle;
import com.rmr.repository.VehicleRepository;
import com.rmr.service.VehicleService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {
    private final VehicleRepository vehicleRepository;

    @Override
    public VehicleDetailResponse createVehicle(CreateVehicleRequest request) {
        // 1. Validación: No permitir placas duplicadas
        if (vehicleRepository.existsByLicensePlate(request.getLicensePlate())) {
            throw new RuntimeException("Error: La placa " + request.getLicensePlate() + " ya está registrada.");
        }

        // 2. Construir la Entidad desde el DTO
        Vehicle vehicle = Vehicle.builder()
                .categoryId(request.getCategoryId())
                .licensePlate(request.getLicensePlate())
                .vin(request.getVin())
                .brand(request.getBrand())
                .model(request.getModel())
                // Convertimos a String para asegurar compatibilidad si tu Entidad usa String
                // para el año
                .year(request.getYear())
                .color(request.getColor())
                .currentStatus("AVAILABLE") // Estado inicial por defecto
                .specifications(request.getSpecifications()) // JSON dinámico tal cual llega
                .build();

        // 3. Guardar en Base de Datos
        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        // 4. Retornar respuesta
        return mapToResponse(savedVehicle);
    }

    @Override
    public List<VehicleDetailResponse> getAllVehicles() {
        return vehicleRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VehicleDetailResponse getVehicleById(Long id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con ID: " + id));
        return mapToResponse(vehicle);
    }

    @Override
    public void updateStatus(Long id, String status) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con ID: " + id));

        vehicle.setCurrentStatus(status);
        vehicleRepository.save(vehicle);
    }

    // Método auxiliar para convertir Entidad -> DTO Response
    private VehicleDetailResponse mapToResponse(Vehicle vehicle) {
        Integer yearInt = null;
        try {
            // Intentamos parsear el año a entero para la respuesta JSON limpia
            yearInt = Integer.valueOf(vehicle.getYear());
        } catch (NumberFormatException e) {
            yearInt = 0;
        }

        return VehicleDetailResponse.builder()
                .id(vehicle.getId())
                .licensePlate(vehicle.getLicensePlate())
                .vin(vehicle.getVin())
                .brand(vehicle.getBrand())
                .model(vehicle.getModel())
                .year(yearInt)
                .color(vehicle.getColor())
                .currentStatus(vehicle.getCurrentStatus())
                .categoryId(vehicle.getCategoryId())
                .categoryName("General") // Podrías enriquecer esto con un repositorio de categorías
                .specifications(vehicle.getSpecifications())
                .createdAt(vehicle.getCreatedAt())
                .build();
    }
}
