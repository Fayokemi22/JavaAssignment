package org.project.pharmacy.data.repository;

import org.project.pharmacy.data.model.Pharmacy;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PharmacyRepository extends MongoRepository<Pharmacy,String> {
}
