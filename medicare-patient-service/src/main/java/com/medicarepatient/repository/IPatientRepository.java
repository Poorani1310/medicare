package com.medicarepatient.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.medicarepatient.model.Patient;

public interface IPatientRepository extends JpaRepository<Patient, Integer> 
{
	Optional<Patient> findByUserId(int userId);

    boolean existsByUserId(Long userId);

    boolean existsByPhone(String phone);
}
