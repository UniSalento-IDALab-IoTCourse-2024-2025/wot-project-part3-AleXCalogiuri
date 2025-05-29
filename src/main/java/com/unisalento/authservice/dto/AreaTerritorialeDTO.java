package com.unisalento.authservice.dto;

import com.unisalento.authservice.model.customObjects.ZonaTerritorio;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AreaTerritorialeDTO {

    private String regione;
    private String provincia;
    private String comune;
    private String cap;
    private String zonaTerritorio;
}
