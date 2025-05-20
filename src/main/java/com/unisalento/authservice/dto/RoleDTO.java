package com.unisalento.authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class RoleDTO {
    private String id;
    private String name;
    private Collection<UserDTO> users;

}
