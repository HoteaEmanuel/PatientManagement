package com.pm.patientservice.service;

import com.pm.patientservice.dto.requestDto.CreatePatientRequestDTO;
import com.pm.patientservice.dto.requestDto.UpdatePatientRequestDTO;
import com.pm.patientservice.dto.responseDto.PatientResponseDTO;
import com.pm.patientservice.exception.EmailAlreadyExistsException;
import com.pm.patientservice.exception.PatientNotFoundException;
import com.pm.patientservice.mapper.PatientMapper;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;


    public List<PatientResponseDTO> getAll() {
        List<Patient> patients = patientRepository.findAllByDeletedAtIsNull();
        return patients.stream().map(PatientMapper::toDTO).toList();
    }

    @Transactional
    public PatientResponseDTO createPatient(CreatePatientRequestDTO request) {
        if (this.patientRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException(
                    "A patient with this email: " + request.getEmail() + " already exists");
        }
        Patient patient = this.patientRepository.save(PatientMapper.toModel(request));
        return PatientMapper.toDTO(patient);
    }

    @Transactional
    public PatientResponseDTO findOne(UUID id) {
        Patient patient = this.patientRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with id: " + id));

        return PatientMapper.toDTO(patient);
    }


    @Transactional
    public PatientResponseDTO updatePatient(UUID id, UpdatePatientRequestDTO request) {
        Patient patient = this.patientRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with id: " + id));

        if (this.patientRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
            throw new EmailAlreadyExistsException(
                    "A patient with this email: " + request.getEmail() + " already exists");
        }

        PatientMapper.copyCommonFields(patient, request);
        return PatientMapper.toDTO(patient);
    }


    @Transactional
    public void deletePatient(UUID id) {
        Patient patient = this.patientRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with id: " + id));
        patient.setDeletedAt(LocalDateTime.now());
    }

    @Transactional
    public PatientResponseDTO restorePatient(UUID id) {
        Patient patient = this.patientRepository.findByIdAndDeletedAtIsNotNull(id)
                .orElseThrow(() -> new PatientNotFoundException("No deleted patient found with id: " + id));
        patient.setDeletedAt(null);
        return PatientMapper.toDTO(patient);
    }

    
    @Transactional
    public void hardDeletePatient(UUID id) {
        Patient patient = this.patientRepository.findById(id)
                .orElseThrow(() -> new PatientNotFoundException("Patient not found with id: " + id));
        this.patientRepository.delete(patient);
    }
}
