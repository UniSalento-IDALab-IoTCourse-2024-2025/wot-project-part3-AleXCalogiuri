package com.unisalento.authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegistrationResponseDTO {

    public final static int OK = 0;
    public final static int EMAIL_ALREADY_EXISTS = 1;
    public final static int GENERIC_ERROR = 2;

    private int result;
    private String message;
    private UserDTO user;

}
