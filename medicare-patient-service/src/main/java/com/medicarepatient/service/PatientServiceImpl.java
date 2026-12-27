package com.medicarepatient.service;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.medicarepatient.dtos.PatientRequestDto;
import com.medicarepatient.dtos.PatientResponseDto;
import com.medicarepatient.exceptions.PatientNotFoundException;
import com.medicarepatient.model.Patient;
import com.medicarepatient.repository.IPatientRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements IPatientService 
{
	private final IPatientRepository patientRepository;
	private final ModelMapper mapper;
	
	@Override
	public void addPatient(PatientRequestDto patientdto) 
	{
		Patient patient = mapper.map(patientdto, Patient.class);
		patientRepository.save(patient);
	}

	@Override
	public PatientResponseDto getPatient(int id) 
	{
		Patient patient = patientRepository.findById(id)
										   .orElseThrow(()->new PatientNotFoundException("Patient not found"));
		return mapper.map(patient, PatientResponseDto.class);
	}
	
	@Override
	public PatientResponseDto getPatientByUserId(int userid) 
	{
		Patient patient = patientRepository.findByUserId(userid)
										   .orElseThrow(()->new PatientNotFoundException("Patient not found"));
		return mapper.map(patient, PatientResponseDto.class);
	}

}
