package com.kortez39.patientmanagement.controller;

import com.kortez39.patientmanagement.service.BmiCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients/{patientId}/bmi")
public class BmiController {

    private BmiCalculationService bmiCalculationService;

    // Ручное внедрение зависимости через setter
    @Autowired
    public void setBmiCalculationService(BmiCalculationService bmiCalculationService) {
        this.bmiCalculationService = bmiCalculationService;
    }

    @GetMapping("/calculate")
    public ResponseEntity<String> calculateBmi(@PathVariable Long patientId) {
        if (bmiCalculationService != null) {
            String result = bmiCalculationService.calculateBmi(patientId);
            return ResponseEntity.ok(result);
        } else {
            return ResponseEntity.status(503).body("BMI service not available");
        }
    }
}