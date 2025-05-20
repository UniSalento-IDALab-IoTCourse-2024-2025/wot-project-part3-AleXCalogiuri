package com.unisalento.authservice.repository;

import com.unisalento.authservice.model.Ente;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IEnteRepository extends MongoRepository<Ente, String> {
}
