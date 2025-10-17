package com.kortez39.patientmanagement.service;

import com.kortez39.patientmanagement.dto.PatientRequest;
import com.kortez39.patientmanagement.dto.PatientResponse;
import com.kortez39.patientmanagement.entity.Patient;
import com.kortez39.patientmanagement.entity.Doctor;
import com.kortez39.patientmanagement.repository.PatientRepository;
import com.kortez39.patientmanagement.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class PatientService {

    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public PatientResponse createPatient(PatientRequest request) {
        if (patientRepository.existsByFirstNameAndLastNameAndMiddleNameAndBirthday(
                request.getFirstName(), request.getLastName(),
                request.getMiddleName(), request.getBirthday())) {
            throw new IllegalArgumentException("Пациент с такими данными уже существует");
        }

        Patient patient = new Patient();
        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setMiddleName(request.getMiddleName());
        patient.setBirthday(request.getBirthday());
        patient.setGender(com.kortez39.patientmanagement.entity.Gender.valueOf(request.getGender().name()));
        patient.setHeight(request.getHeight());
        patient.setWeight(request.getWeight());

        if (request.getDoctorIds() != null && !request.getDoctorIds().isEmpty()) {
            Set<Doctor> doctors = new HashSet<>(doctorRepository.findAllById(request.getDoctorIds()));
            patient.setDoctors(doctors);
        }

        Patient savedPatient = patientRepository.save(patient);
        return convertToResponse(savedPatient);
    }

    @Transactional(readOnly = true)
    public Page<PatientResponse> getAllPatients(Pageable pageable) {
        return patientRepository.findAll(pageable).map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    public PatientResponse getPatientById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Пациент не найден с ID: " + id));
        return convertToResponse(patient);
    }

    public PatientResponse updatePatient(Long id, PatientRequest request) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Пациент не найден с ID: " + id));

        patient.setFirstName(request.getFirstName());
        patient.setLastName(request.getLastName());
        patient.setMiddleName(request.getMiddleName());
        patient.setBirthday(request.getBirthday());
        patient.setGender(com.kortez39.patientmanagement.entity.Gender.valueOf(request.getGender().name()));
        patient.setHeight(request.getHeight());
        patient.setWeight(request.getWeight());

        if (request.getDoctorIds() != null) {
            Set<Doctor> doctors = new HashSet<>(doctorRepository.findAllById(request.getDoctorIds()));
            patient.setDoctors(doctors);
        }

        Patient updatedPatient = patientRepository.save(patient);
        return convertToResponse(updatedPatient);
    }

    public void deletePatient(Long id) {
        if (!patientRepository.existsById(id)) {
            throw new IllegalArgumentException("Пациент не найден с ID: " + id);
        }
        patientRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public Page<PatientResponse> searchPatients(String searchTerm, Pageable pageable) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return patientRepository.findAll(pageable).map(this::convertToResponse);
        }
        return patientRepository.findByFullNameContainingIgnoreCase(searchTerm, pageable)
                .map(this::convertToResponse);
    }

    private PatientResponse convertToResponse(Patient patient) {
        PatientResponse response = new PatientResponse();
        response.setId(patient.getId());
        response.setFirstName(patient.getFirstName());
        response.setLastName(patient.getLastName());
        response.setMiddleName(patient.getMiddleName());
        response.setBirthday(patient.getBirthday());
        response.setGender(com.kortez39.patientmanagement.dto.Gender.valueOf(patient.getGender().name()));
        response.setHeight(patient.getHeight());
        response.setWeight(patient.getWeight());
        response.setCreatedAt(patient.getCreatedAt());
        response.setUpdatedAt(patient.getUpdatedAt());
        return response;
    }
}