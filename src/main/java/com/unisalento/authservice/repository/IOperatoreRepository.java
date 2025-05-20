package com.unisalento.authservice.repository;

import com.unisalento.authservice.model.Operatore;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IOperatoreRepository extends MongoRepository<Operatore, String> {
}
