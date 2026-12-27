package com.medicarepatient.service;

import java.util.Optional;

import com.medicarepatient.dtos.PatientRequestDto;
import com.medicarepatient.dtos.PatientResponseDto;

public interface IPatientService 
{
	void addPatient(PatientRequestDto patient);
	PatientResponseDto getPatient(int id);
	PatientResponseDto getPatientByUserId(int userid);
}
