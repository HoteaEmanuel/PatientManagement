package com.pm.patientservice.controller;

import com.pm.patientservice.dto.requestDto.CreatePatientRequestDTO;
import com.pm.patientservice.dto.requestDto.UpdatePatientRequestDTO;
import com.pm.patientservice.dto.responseDto.PatientResponseDTO;
import com.pm.patientservice.service.PatientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public ResponseEntity<List<PatientResponseDTO>> getAll() {
        return ResponseEntity.ok(this.patientService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> getOne(@PathVariable UUID id) {
        return ResponseEntity.ok(this.patientService.findOne(id));
    }

    @PostMapping
    public ResponseEntity<PatientResponseDTO> createPatient(@Valid @RequestBody CreatePatientRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(this.patientService.createPatient(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PatientResponseDTO> updatePatient(
            @PathVariable UUID id, @Valid @RequestBody UpdatePatientRequestDTO request) {
        return ResponseEntity.ok(this.patientService.updatePatient(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePatient(
            @PathVariable UUID id
    ) {
        this.patientService.deletePatient(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/restore")
    public ResponseEntity<PatientResponseDTO> restorePatient(@PathVariable UUID id) {
        return ResponseEntity.ok(this.patientService.restorePatient(id));
    }

    /** Hard delete ***/
    @DeleteMapping("/{id}/permanent")
    public ResponseEntity<Void> hardDeletePatient(@PathVariable UUID id) {
        this.patientService.hardDeletePatient(id);
        return ResponseEntity.noContent().build();
    }
}
