package com.unisalento.authservice.model.customObjects;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class AreaTerritoriale {
    private String regione;
    private String provincia;
    private String comune;
    private ZonaTerritorio zonaTerritorio;
}
