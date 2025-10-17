package com.kortez39.patientmanagement.repository;

import com.kortez39.patientmanagement.entity.Patient;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>, JpaSpecificationExecutor<Patient> {

    boolean existsByFirstNameAndLastNameAndMiddleNameAndBirthday(
            String firstName, String lastName, String middleName, LocalDate birthday);

    @Query("SELECT p FROM Patient p WHERE " +
            "LOWER(p.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR " +
            "LOWER(p.lastName) LIKE LOWER(CONCAT('%', :name, '%')) OR " +
            "LOWER(p.middleName) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Patient> findByFullNameContainingIgnoreCase(@Param("name") String name, Pageable pageable);
}