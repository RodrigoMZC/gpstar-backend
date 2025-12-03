package com.rmr.service;

import com.rmr.model.dto.request.CreateAssignmentRequest;
import com.rmr.model.entity.DailyAssignment;

public interface AssignmentService {
    // Asignar un chofer a un vehículo (Inicio de turno)
    DailyAssignment createAssignment(CreateAssignmentRequest request);

    // Finalizar turno
    DailyAssignment endAssignment(Long assignmentId, Double endOdometer);
    DailyAssignment getActiveAssignment(Long vehicleId);
}
