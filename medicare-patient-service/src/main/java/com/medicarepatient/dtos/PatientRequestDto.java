package com.medicarepatient.dtos;

import java.time.LocalDate;

import jakarta.persistence.Column;

public class PatientRequestDto 
{
	private int userId;
    private String patientName;
    private LocalDate dateOfBirth;
    private String gender;
    private int phone;
    private String bloodGroup;
    private String address;
}
