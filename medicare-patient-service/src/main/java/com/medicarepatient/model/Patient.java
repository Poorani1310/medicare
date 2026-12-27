package com.medicarepatient.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "patients")
public class Patient 
{
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // ID from Auth Service; not a cross-database foreign key
    @Column(nullable = false, unique = true)
    private int userId;

    @Column(nullable = false)
    private String patientName;

    private LocalDate dateOfBirth;

    private String gender;

    @Column(unique = true)
    private int phone;

    private String bloodGroup;

    private String address;

}
