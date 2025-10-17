package com.kortez39.patientmanagement.controller;

import com.kortez39.patientmanagement.dto.BmrCalculationRequest;
import com.kortez39.patientmanagement.dto.BmrCalculationResult;
import com.kortez39.patientmanagement.entity.BmrHistory;
import com.kortez39.patientmanagement.service.BmrCalculationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients/{patientId}/bmr")
public class BmrController {

    private final BmrCalculationService bmrCalculationService;

    // Явное внедрение зависимости через конструктор
    @Autowired
    public BmrController(BmrCalculationService bmrCalculationService) {
        this.bmrCalculationService = bmrCalculationService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<BmrCalculationResult> calculateBmr(
            @PathVariable Long patientId,
            @RequestBody @Valid BmrCalculationRequest request) {
        BmrCalculationResult result = bmrCalculationService.calculateBmr(patientId, request);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/history")
    public ResponseEntity<Page<BmrHistory>> getBmrHistory(
            @PathVariable Long patientId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<BmrHistory> history = bmrCalculationService.getBmrHistory(patientId, pageable);
        return ResponseEntity.ok(history);
    }
}