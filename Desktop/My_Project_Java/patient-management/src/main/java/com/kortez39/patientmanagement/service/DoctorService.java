package com.kortez39.patientmanagement.service;

import com.kortez39.patientmanagement.dto.DoctorRequest;
import com.kortez39.patientmanagement.dto.DoctorResponse;
import com.kortez39.patientmanagement.entity.Doctor;
import com.kortez39.patientmanagement.repository.DoctorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorResponse createDoctor(DoctorRequest request) {
        Doctor doctor = new Doctor();
        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setMiddleName(request.getMiddleName());

        Doctor savedDoctor = doctorRepository.save(doctor);
        return convertToResponse(savedDoctor);
    }

    @Transactional(readOnly = true)
    public Page<DoctorResponse> getAllDoctors(Pageable pageable) {
        return doctorRepository.findAll(pageable).map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    public DoctorResponse getDoctorById(Long id) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Врач не найден с ID: " + id));
        return convertToResponse(doctor);
    }

    public DoctorResponse updateDoctor(Long id, DoctorRequest request) {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Врач не найден с ID: " + id));

        doctor.setFirstName(request.getFirstName());
        doctor.setLastName(request.getLastName());
        doctor.setMiddleName(request.getMiddleName());

        Doctor updatedDoctor = doctorRepository.save(doctor);
        return convertToResponse(updatedDoctor);
    }

    public void deleteDoctor(Long id) {
        if (!doctorRepository.existsById(id)) {
            throw new IllegalArgumentException("Врач не найден с ID: " + id);
        }
        doctorRepository.deleteById(id);
    }

    private DoctorResponse convertToResponse(Doctor doctor) {
        DoctorResponse response = new DoctorResponse();
        response.setId(doctor.getId());
        response.setFirstName(doctor.getFirstName());
        response.setLastName(doctor.getLastName());
        response.setMiddleName(doctor.getMiddleName());
        return response;
    }
}