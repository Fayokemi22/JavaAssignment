package org.project.hospitalmanagementapp.data.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@Document
@NoArgsConstructor

public class Patient {
    @Id
    private String patientId;
    private String name;
    @CreatedDate
    private LocalDate dateOfBirth;
    private Gender gender;
    private BloodType bloodType;
    private Genotype genotype;
    private MaritalStatus maritalStatus;
    private String email;
    private String address;



}
