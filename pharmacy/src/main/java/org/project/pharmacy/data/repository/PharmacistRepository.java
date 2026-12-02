package org.project.pharmacy.data.repository;

import org.project.pharmacy.data.model.Pharmacist;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PharmacistRepository extends MongoRepository<Pharmacist,String> {
}
