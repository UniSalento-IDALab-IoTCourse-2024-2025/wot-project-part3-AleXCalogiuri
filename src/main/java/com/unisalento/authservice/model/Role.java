package com.unisalento.authservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.Collection;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    @Id
    private String id;

    @Field("nomeRuolo")
    private String name; // ROLE_ADMIN,ROLE_USER,ROLE_OPERATORE

    @Field("userIdx")
    private Collection<User> users;

    @Field("privilegi")
    private Collection<Privilege> privileges;

    public Role(String name) {
        this.name = name;
    }
}
