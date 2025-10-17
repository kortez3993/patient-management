package com.kortez39.patientmanagement.repository;

import com.kortez39.patientmanagement.entity.BmrHistory;
import com.kortez39.patientmanagement.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BmrHistoryRepository extends JpaRepository<BmrHistory, Long> {

    Page<BmrHistory> findByPatientOrderByCalculatedAtDesc(Patient patient, Pageable pageable);
}