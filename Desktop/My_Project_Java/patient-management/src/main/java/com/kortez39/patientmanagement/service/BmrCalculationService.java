package com.kortez39.patientmanagement.service;

import com.kortez39.patientmanagement.dto.BmrCalculationRequest;
import com.kortez39.patientmanagement.dto.BmrCalculationResult;
import com.kortez39.patientmanagement.dto.BmrFormula;
import com.kortez39.patientmanagement.entity.BmrHistory;
import com.kortez39.patientmanagement.entity.Patient;
import com.kortez39.patientmanagement.repository.BmrHistoryRepository;
import com.kortez39.patientmanagement.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;

@Service
@Transactional
public class BmrCalculationService {

    private final PatientRepository patientRepository;
    private final BmrHistoryRepository bmrHistoryRepository;

    public BmrCalculationService(PatientRepository patientRepository, BmrHistoryRepository bmrHistoryRepository) {
        this.patientRepository = patientRepository;
        this.bmrHistoryRepository = bmrHistoryRepository;
    }

    public BmrCalculationResult calculateBmr(Long patientId, BmrCalculationRequest request) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Пациент не найден с ID: " + patientId));

        if (patient.getWeight() == null || patient.getHeight() == null) {
            throw new IllegalArgumentException("Для расчета BMR необходимы вес и рост пациента");
        }

        int age = calculateAge(patient.getBirthday());
        double bmr;

        // Проверяем, что пол пациента указан
        if (patient.getGender() == null) {
            throw new IllegalArgumentException("Для расчета BMR необходимо указать пол пациента");
        }

        switch (request.getFormula()) {
            case MIFFLIN_ST_JEOR:
                bmr = calculateMifflinStJeor(patient.getWeight(), patient.getHeight(), age, patient.getGender());
                break;
            case HARRIS_BENEDICT:
                bmr = calculateHarrisBenedict(patient.getWeight(), patient.getHeight(), age, patient.getGender());
                break;
            default:
                throw new IllegalArgumentException("Неизвестная формула: " + request.getFormula());
        }

        // Сохраняем историю расчета
        BmrHistory history = new BmrHistory();
        history.setPatient(patient);
        history.setFormula(request.getFormula().name());
        history.setBmrValue(bmr);
        history.setCalculatedAt(LocalDateTime.now());
        bmrHistoryRepository.save(history);

        return new BmrCalculationResult(bmr, request.getFormula(), LocalDateTime.now());
    }

    @Transactional(readOnly = true)
    public Page<BmrHistory> getBmrHistory(Long patientId, Pageable pageable) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new IllegalArgumentException("Пациент не найден с ID: " + patientId));

        return bmrHistoryRepository.findByPatientOrderByCalculatedAtDesc(patient, pageable);
    }

    private int calculateAge(LocalDate birthday) {
        return Period.between(birthday, LocalDate.now()).getYears();
    }

    private double calculateMifflinStJeor(Double weight, Integer height, int age, com.kortez39.patientmanagement.entity.Gender gender) {
        if (gender == com.kortez39.patientmanagement.entity.Gender.MALE) {
            return (10 * weight) + (6.25 * height) - (5 * age) + 5;
        } else {
            return (10 * weight) + (6.25 * height) - (5 * age) - 161;
        }
    }

    private double calculateHarrisBenedict(Double weight, Integer height, int age, com.kortez39.patientmanagement.entity.Gender gender) {
        if (gender == com.kortez39.patientmanagement.entity.Gender.MALE) {
            return 88.362 + (13.397 * weight) + (4.799 * height) - (5.677 * age);
        } else {
            return 447.593 + (9.247 * weight) + (3.098 * height) - (4.330 * age);
        }
    }
}