package org.project.hospitalmanagementapp.data.repository;

import org.project.hospitalmanagementapp.data.model.Nurse;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NurseRepository extends MongoRepository<Nurse, String> {
}
