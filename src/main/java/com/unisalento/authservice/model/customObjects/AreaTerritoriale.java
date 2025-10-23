package com.unisalento.authservice.model.customObjects;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class AreaTerritoriale {
    private String regione;
    private String provincia;
    private String comune;
    private String cap;
    private ZonaTerritorio zonaTerritorio;

    public AreaTerritoriale(String regione, String provincia, String comune,String cap, ZonaTerritorio zonaTerritorio) {
        this.regione = regione;
        this.provincia = provincia;
        this.comune = comune;
        this.cap = cap;
        this.zonaTerritorio = zonaTerritorio;
    }
}
