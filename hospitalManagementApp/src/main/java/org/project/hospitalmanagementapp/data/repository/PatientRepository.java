package org.project.hospitalmanagementapp.data.repository;

import org.project.hospitalmanagementapp.data.model.Patient;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PatientRepository extends MongoRepository<Patient, String> {

}
