package com.kortez39.patientmanagement.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "bmr_history")
@Data
@NoArgsConstructor
public class BmrHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private Patient patient;

    private String formula; // "MIFFLIN_ST_JEOR" или "HARRIS_BENEDICT"
    private Double bmrValue;

    @CreationTimestamp
    private LocalDateTime calculatedAt;
}