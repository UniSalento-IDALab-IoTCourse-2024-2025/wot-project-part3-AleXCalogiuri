package com.unisalento.authservice.repository;

import com.unisalento.authservice.model.Privilege;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IPrivilegeRepository extends MongoRepository<Privilege, String> {
    Privilege findByName(String name);
}
