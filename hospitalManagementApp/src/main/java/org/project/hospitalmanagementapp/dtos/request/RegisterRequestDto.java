package org.project.hospitalmanagementapp.dtos.request;

import lombok.Data;
import org.project.hospitalmanagementapp.data.model.*;

@Data
public class RegisterRequestDto {
    private String name;
    private String email;
    private String address;
    private Gender gender;
    private BloodType bloodType;
    private String dateOfBirth;
    private MaritalStatus maritalStatus;
    private Genotype genotype;
    private Department department;
}
