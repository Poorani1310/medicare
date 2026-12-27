package com.medicarepatient.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.medicarepatient.dtos.PatientRequestDto;
import com.medicarepatient.service.IPatientService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/patient-api/v1")
@RequiredArgsConstructor
public class PatientController 
{
	private final IPatientService patientService;
	
	@PostMapping("/patient")
	ResponseEntity<Void> addPatient(@RequestBody PatientRequestDto patient)
	{
		patientService.addPatient(patient);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	
	@GetMapping("/patient/id")
	ResponseEntity<Void> getPatient(@PathVariable int id)
	{
		patientService.getPatient(id);
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
	
}
