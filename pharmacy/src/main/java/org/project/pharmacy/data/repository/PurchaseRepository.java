package org.project.pharmacy.data.repository;

import org.project.pharmacy.data.model.Purchase;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseRepository extends MongoRepository<Purchase,Long> {
}
