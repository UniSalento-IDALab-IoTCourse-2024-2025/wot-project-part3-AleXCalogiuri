package com.unisalento.authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class UserDTO {
    private String userId;
    private String nome;
    private String cognome;
    private String email;
    private String role;
    private String password;
    private boolean isOperatoreSetted;
}
