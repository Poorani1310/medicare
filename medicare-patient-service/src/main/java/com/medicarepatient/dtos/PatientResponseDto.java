package com.medicarepatient.dtos;

import java.time.LocalDate;

public class PatientResponseDto 
{
	private int id;
	private int userId;
    private String patientName;
    private LocalDate dateOfBirth;
    private String gender;
    private int phone;
    private String bloodGroup;
    private String address;
}
