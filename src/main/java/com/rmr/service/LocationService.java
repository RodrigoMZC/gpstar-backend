package com.rmr.service;

import com.rmr.model.dto.request.LocationUpdateRequest;
import com.rmr.model.entity.VehicleLocation;

public interface LocationService {
    // Guardar una nueva posición enviada por el GPS
    void saveLocation(Long vehicleId, LocationUpdateRequest request);

    // Obtener última posición (para el mapa en vivo)
    VehicleLocation getLastLocation(Long vehicleId);
}
