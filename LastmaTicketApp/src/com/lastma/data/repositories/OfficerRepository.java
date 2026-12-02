package com.lastma.data.repositories;

import com.lastma.data.models.Officer;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OfficerRepository extends MongoRepository<Officer, String> {
}
