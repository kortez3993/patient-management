package com.kortez39.patientmanagement.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BmiCalculationService {

    public String calculateBmi(Long patientId) {
        // Упрощенная реализация - возвращаем фиктивный результат
        double bmi = 22.5 + (patientId % 10) * 0.1;

        String category;
        if (bmi < 18.5) {
            category = "Underweight";
        } else if (bmi < 25) {
            category = "Normal weight";
        } else if (bmi < 30) {
            category = "Overweight";
        } else {
            category = "Obese";
        }

        return String.format("Patient ID: %d - BMI: %.1f (%s)", patientId, bmi, category);
    }
}