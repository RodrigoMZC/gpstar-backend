package com.rmr.service;

import java.util.List;

import com.rmr.model.dto.request.CreateVehicleRequest;
import com.rmr.model.dto.response.VehicleDetailResponse;

public interface VehicleService {
    VehicleDetailResponse createVehicle(CreateVehicleRequest request);
    List<VehicleDetailResponse> getAllVehicles();
    VehicleDetailResponse getVehicleById(Long id);
    void updateStatus(Long id, String status);
}
