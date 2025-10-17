package com.kortez39.patientmanagement.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
public class PatientResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String middleName;
    private LocalDate birthday;
    private Gender gender;
    private Integer height;
    private Double weight;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Set<DoctorResponse> doctors;
}