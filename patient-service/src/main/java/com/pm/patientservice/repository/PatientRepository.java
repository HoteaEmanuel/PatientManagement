package com.pm.patientservice.repository;

import com.pm.patientservice.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    List<Patient> findAllByDeletedAtIsNull();

    Optional<Patient> findByIdAndDeletedAtIsNull(UUID id);

    Optional<Patient> findByIdAndDeletedAtIsNotNull(UUID id);

    // Deliberately includes soft-deleted patients: their row still holds the unique email
    boolean existsByEmail(String email);

    boolean existsByEmailAndIdNot(String email, UUID id);
}
