package com.kortez39.patientmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.Set;

@Data
@NoArgsConstructor
public class PatientRequest {
    @NotBlank(message = "Имя обязательно")
    private String firstName;

    @NotBlank(message = "Фамилия обязательна")
    private String lastName;

    private String middleName;

    @NotNull(message = "Дата рождения обязательна")
    private LocalDate birthday;

    @NotNull(message = "Пол обязателен")
    private Gender gender;

    @NotNull(message = "Рост обязателен")
    @Min(value = 1, message = "Рост должен быть положительным числом")
    private Integer height;

    @NotNull(message = "Вес обязателен")
    @Min(value = 1, message = "Вес должен быть положительным числом")
    private Double weight;

    private Set<Long> doctorIds;
}