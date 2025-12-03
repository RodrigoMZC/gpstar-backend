package com.rmr.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rmr.model.dto.request.CreateVehicleRequest;
import com.rmr.model.dto.response.VehicleDetailResponse;
import com.rmr.service.VehicleService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleService vehicleService;

    // Obtener todos los vehículos
    @GetMapping
    public ResponseEntity<List<VehicleDetailResponse>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    // Obtener un vehículo por ID
    @GetMapping("/{id}")
    public ResponseEntity<VehicleDetailResponse> getVehicleById(@PathVariable Long id) {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }

    // Registrar un nuevo vehículo
    @PostMapping
    public ResponseEntity<VehicleDetailResponse> createVehicle(@Valid @RequestBody CreateVehicleRequest request) {
        VehicleDetailResponse response = vehicleService.createVehicle(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Actualizar estado (ej: de AVAILABLE a MAINTENANCE)
    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(@PathVariable Long id, @RequestParam String status) {
        vehicleService.updateStatus(id, status);
        return ResponseEntity.noContent().build();
    }
}
