package com.unisalento.authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class AuthenticationResponseDTO {
    public static final String BAD_CREDENTIALS = "Bad credentials";
    public static final String LOGIN_OK = "ok";
    private String jwt;
    private String role;
    private String message;

}
