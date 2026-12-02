package com.pm.patientservice.dto.requestDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Fields shared by the create and update requests.
 */
@Getter
@Setter
@NoArgsConstructor
public abstract class PatientBaseRequestDTO {
    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 100, message = "Name must be within 3-100 characters long")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Size(min = 3, max = 100, message = "Email must be within 3-100 characters long")
    private String email;

    @NotBlank(message = "Address is required")
    @Size(max = 255, message = "Address must be at most 255 characters long")
    private String address;

    @NotBlank(message = "Phone is required")
    @Size(max = 255, message = "Phone must be at most 255 characters long")
    private String phone;

    @NotNull(message = "Date of birth is required")
    private LocalDate dateOfBirth;
}
