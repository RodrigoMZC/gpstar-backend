package com.rmr.model.dto.request;

import java.util.Map;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateVehicleRequest {
    @NotNull(message = "La categoría es obligatoria")
    private Integer categoryId;

    @NotBlank(message = "La placa es obligatoria")
    private String licensePlate;

    @NotBlank(message = "El VIN es obligatorio")
    private String vin;

    @NotBlank(message = "La marca es obligatoria")
    private String brand;

    @NotBlank(message = "El modelo es obligatorio")
    private String model;

    @NotNull(message = "El año es obligatorio")
    @Min(value = 1900, message = "Año inválido")
    private Integer year;

    private String color;

    // Aquí recibimos el JSON dinámico (ej: {"cilindraje": "150cc"})
    private Map<String, Object> specifications;
}
