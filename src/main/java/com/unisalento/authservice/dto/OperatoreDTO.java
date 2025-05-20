package com.unisalento.authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class OperatoreDTO {
    private String operatoreId;
    private String userId;
    private String emailAziendale;
    private String mansione;
    private String enteId;
}
