package com.rmr.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rmr.model.dto.request.LocationUpdateRequest;
import com.rmr.model.entity.VehicleLocation;
import com.rmr.service.LocationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/vehicles")
@RequiredArgsConstructor
public class LocationController {
    private final LocationService locationService;

    // Endpoint para que el dispositivo GPS envíe la ubicación
    // URL: POST /api/vehicles/{id}/location
    @PostMapping("/{vehicleId}/location")
    public ResponseEntity<Void> updateLocation(
            @PathVariable Long vehicleId,
            @Valid @RequestBody LocationUpdateRequest request) {
        
        locationService.saveLocation(vehicleId, request);
        return ResponseEntity.ok().build();
    }

    // Endpoint para el mapa en vivo (Frontend)
    // URL: GET /api/vehicles/{id}/location
    @GetMapping("/{vehicleId}/location")
    public ResponseEntity<VehicleLocation> getLastLocation(@PathVariable Long vehicleId) {
        return ResponseEntity.ok(locationService.getLastLocation(vehicleId));
    }
}
