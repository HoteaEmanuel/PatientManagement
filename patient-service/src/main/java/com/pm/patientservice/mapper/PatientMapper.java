package com.pm.patientservice.mapper;

import com.pm.patientservice.dto.requestDto.CreatePatientRequestDTO;
import com.pm.patientservice.dto.requestDto.PatientBaseRequestDTO;
import com.pm.patientservice.dto.responseDto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;

public class PatientMapper {
    public static PatientResponseDTO toDTO(Patient patient) {
        return new PatientResponseDTO(patient.getId().toString(), patient.getName(), patient.getEmail(),
                patient.getAddress(),
                patient.getDateOrBirth().toString());
    }

    public static Patient toModel(CreatePatientRequestDTO request) {
        Patient patient = copyCommonFields(new Patient(), request);
        patient.setRegisterDate(request.getRegisterDate());
        return patient;
    }

    public static <T extends PatientBaseRequestDTO> Patient copyCommonFields(Patient patient, T request) {
        patient.setName(request.getName());
        patient.setEmail(request.getEmail());
        patient.setAddress(request.getAddress());
        patient.setPhone(request.getPhone());
        patient.setDateOrBirth(request.getDateOfBirth());
        return patient;
    }
}
