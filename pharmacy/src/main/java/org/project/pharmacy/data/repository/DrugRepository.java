package org.project.pharmacy.data.repository;

import org.project.pharmacy.data.model.Drug;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DrugRepository extends MongoRepository<Drug,Long> {
}
