package com.pm.patientservice.dto.responseDto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Setter
@Getter
@ToString
public class PatientResponseDTO {
    private String id;
    private String name;
    private String email;
    private String address;
    private String dateOrBirth;


}
