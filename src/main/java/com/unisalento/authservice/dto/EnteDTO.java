package com.unisalento.authservice.dto;

import com.unisalento.authservice.model.customObjects.TipologiaEnte;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EnteDTO {
    private String enteId;
    private String nomeEnte;
    private String tipologiaEnte;
    private AreaTerritorialeDTO areaTerritoriale;

}
