package com.unisalento.authservice.repository;

import com.unisalento.authservice.model.Ente;
import com.unisalento.authservice.model.customObjects.AreaTerritoriale;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface IEnteRepository extends MongoRepository<Ente, String> {
    @Override
    <S extends Ente> S save(S entity);

    @Override
    Optional<Ente> findById(String s);

    boolean existsByNomeEnte(String nome);

    boolean existsByAreaGestita(AreaTerritoriale areaGestita);
    @Override
    void delete(Ente entity);

    @Override
    void deleteById(String s);
}
