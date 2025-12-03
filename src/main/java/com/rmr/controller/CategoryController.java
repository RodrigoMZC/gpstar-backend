package com.rmr.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rmr.model.entity.VehicleCategory;
import com.rmr.repository.VehicleCategoryRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final VehicleCategoryRepository categoryRepository;

    @GetMapping
    public ResponseEntity<List<VehicleCategory>> getAllCategories() {
        return ResponseEntity.ok(categoryRepository.findAll());
    }
}
