package org.project.pharmacy.data.repository;

import org.project.pharmacy.data.model.Admin;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AdminRepository extends MongoRepository<Admin,Long> {

}
