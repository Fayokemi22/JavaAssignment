package com.lastma.data.repositories;

import com.lastma.data.models.Offense;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OffenseRepository extends MongoRepository<Offense, String> {
}
