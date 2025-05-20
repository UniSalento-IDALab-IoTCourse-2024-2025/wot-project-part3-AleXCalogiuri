package com.unisalento.authservice.repository;

import com.unisalento.authservice.model.Role;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IRoleRepository extends MongoRepository<Role, String> {

    Role findByName(String name);
}
