package com.kortez39.patientmanagement.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class BmrCalculationResult {
    private Double bmrValue;
    private BmrFormula formula;
    private LocalDateTime calculatedAt;

    public BmrCalculationResult(Double bmrValue, BmrFormula formula, LocalDateTime calculatedAt) {
        this.bmrValue = bmrValue;
        this.formula = formula;
        this.calculatedAt = calculatedAt;
    }
}