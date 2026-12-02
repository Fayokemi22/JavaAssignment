package org.project.hospitalmanagementapp;

 import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.project.hospitalmanagementapp.data.model.*;
import org.project.hospitalmanagementapp.dtos.request.RegisterRequestDto;
import org.project.hospitalmanagementapp.dtos.response.RegisterResponseDto;
import org.project.hospitalmanagementapp.services.NurseServicesImpl;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

 import static org.junit.jupiter.api.Assertions.assertEquals;


//@SpringBootTest
class HospitalManagementAppApplicationTests {

    Patient patient;
    NurseServicesImpl nurseServices;

    @BeforeEach
    void setUp() {
        patient = new Patient();
    }
@Test
void testThatPatientCanBeRegister(){
        RegisterRequestDto registration = new RegisterRequestDto();
    registration.setAddress("15, Tollam Street");
    registration.setBloodType(BloodType.A_NEGATIVE);
    registration.setDateOfBirth("12-01-2004");
    registration.setEmail("tony@gmail.com");
    registration.setGender(Gender.FEMALE);
    registration.setName("Tony");
    registration.setMaritalStatus(MaritalStatus.SINGLE);
    registration.setGenotype(Genotype.AA);
nurseServices.registerPatient(registration);

RegisterResponseDto response = new RegisterResponseDto();
response.setName(registration.getName());
response.setEmail(registration.getEmail());

assertEquals(response.getEmail(),registration.getEmail());
}

}
