package com.pm.patientservice.dto.requestDto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class CreatePatientRequestDTO extends PatientBaseRequestDTO {
    @NotNull(message = "Register date is required")
    private LocalDate registerDate;
}
