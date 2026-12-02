package org.project.pharmacy.data.repository;

import org.project.pharmacy.data.model.Request;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RequestRepository extends MongoRepository<Request,Long> {
}
