package com.rmr.model.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateAssignmentRequest {
    @NotNull(message = "El ID del conductor es obligatorio")
    private Long userId;

    @NotNull(message = "El ID del vehículo es obligatorio")
    private Long vehicleId;

    // Si no se envía fecha, el backend usará "hoy"
    private LocalDate assignedDate;

    // Si no se envía hora, el backend usará "ahora"
    private LocalDateTime startTime;

    private BigDecimal startOdometer;
    private String notes;
}
