package com.unisalento.authservice.repository;

import com.unisalento.authservice.model.Operatore;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface IOperatoreRepository extends MongoRepository<Operatore, String> {
    @Override
    <S extends Operatore> S save(S entity);

    @Override
    Optional<Operatore> findById(String s);

    @Override
    void deleteById(String s);

    @Override
    List<Operatore> findAll();
}
