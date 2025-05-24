package com.unisalento.authservice.repository;

import com.unisalento.authservice.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface IUserRepository extends MongoRepository<User, String> {
    @Override
    List<User> findAll();

    @Override
    <S extends User> S save(S entity);

    @Override
    Optional<User> findById(String s);

    @Override
    void deleteById(String s);

    @Override
    <S extends User> List<S> saveAll(Iterable<S> entities);

    Optional<User> findByEmail(String email);

}
