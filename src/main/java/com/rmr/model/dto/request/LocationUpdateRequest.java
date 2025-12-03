package com.rmr.model.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LocationUpdateRequest {
    @NotNull(message = "La latitud es obligatoria")
    private Double latitude;

    @NotNull(message = "La longitud es obligatoria")
    private Double longitude;

    private Double speed; // Km/h
    private Double heading; // 0-360 grados

    // Opcional: El dispositivo GPS podría enviar su propio timestamp
    // Si es null, el servidor pondrá la hora actual
    private String capturedAt;
}
