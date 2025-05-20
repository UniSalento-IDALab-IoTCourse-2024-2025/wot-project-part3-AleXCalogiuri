package com.unisalento.authservice.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class User {
    @Id
    private String userId;

    @Field("nome")
    private String nome;
    @Field("cognome")
    private String cognome;
    @Field("emailPersonale")
    private String email;
    @Field("password")
    private String password;

    @Field("role")
    private Role role;

    @Field("creatoIl")
    private LocalDateTime creationDate;

}
