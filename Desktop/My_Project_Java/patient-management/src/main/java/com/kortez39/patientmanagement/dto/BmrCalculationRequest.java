package com.kortez39.patientmanagement.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BmrCalculationRequest {
    @NotNull(message = "Формула расчета обязательна")
    private BmrFormula formula;
}