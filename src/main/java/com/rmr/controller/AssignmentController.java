package com.rmr.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rmr.model.dto.request.CreateAssignmentRequest;
import com.rmr.model.entity.DailyAssignment;
import com.rmr.service.AssignmentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {
    private final AssignmentService assignmentService;

    // Crear una nueva asignación (Inicio de turno)
    @PostMapping
    public ResponseEntity<DailyAssignment> createAssignment(@Valid @RequestBody CreateAssignmentRequest request) {
        DailyAssignment assignment = assignmentService.createAssignment(request);
        return new ResponseEntity<>(assignment, HttpStatus.CREATED);
    }

    // Finalizar una asignación (Fin de turno)
    // Se requiere el odómetro final para cerrar el registro
    @PostMapping("/{id}/end")
    public ResponseEntity<DailyAssignment> endAssignment(
            @PathVariable Long id,
            @RequestParam Double endOdometer) {
        return ResponseEntity.ok(assignmentService.endAssignment(id, endOdometer));
    }

    @GetMapping("/vehicle/{vehicleId}/active")
    public ResponseEntity<DailyAssignment> getActiveAssignment(@PathVariable Long vehicleId) {
        return ResponseEntity.ok(assignmentService.getActiveAssignment(vehicleId));
    }
}
