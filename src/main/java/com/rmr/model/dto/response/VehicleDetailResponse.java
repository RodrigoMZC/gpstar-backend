package com.rmr.model.dto.response;

import java.time.LocalDateTime;
import java.util.Map;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VehicleDetailResponse {
    private Long id;
    private String licensePlate;
    private String vin;
    private String brand;
    private String model;
    private Integer year;
    private String color;
    private String currentStatus;

    // Aplanamos la info de la categoría para facilitar la lectura en el frontend
    private Integer categoryId;
    private String categoryName;

    // El JSON dinámico
    private Map<String, Object> specifications;

    private LocalDateTime createdAt;
}
