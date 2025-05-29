package com.unisalento.authservice.components;

import com.unisalento.authservice.dto.AreaTerritorialeDTO;
import com.unisalento.authservice.dto.EnteDTO;
import com.unisalento.authservice.model.Ente;
import com.unisalento.authservice.model.customObjects.AreaTerritoriale;
import com.unisalento.authservice.model.customObjects.TipologiaEnte;
import com.unisalento.authservice.model.customObjects.ZonaTerritorio;
import org.springframework.stereotype.Component;

@Component
public class EnteUTL {

    public EnteDTO toEnteDTO(Ente ente) {
        EnteDTO enteToBuild = EnteDTO.builder()
                .nomeEnte(ente.getNomeEnte())
                .tipologiaEnte(String.valueOf(ente.getTipologiaEnte()))
                .build();
        enteToBuild.setAreaTerritoriale(toAreaTerritorialeDTO(ente.getAreaGestita()));
        return enteToBuild;
    }

    public Ente toEnte(EnteDTO ente) {
        Ente enteToBuild = Ente.builder()
                .nomeEnte(ente.getNomeEnte())
                .tipologiaEnte(TipologiaEnte.valueOf(ente.getTipologiaEnte()))
                .build();
        enteToBuild.setAreaGestita(toAreaTerritoriale(ente.getAreaTerritoriale()));
        return enteToBuild;
    }


    private AreaTerritorialeDTO toAreaTerritorialeDTO(AreaTerritoriale areaTerritoriale) {
        return new AreaTerritorialeDTO(areaTerritoriale.getRegione(),
                areaTerritoriale.getProvincia(),
                areaTerritoriale.getComune(),
                areaTerritoriale.getCap(),
                String.valueOf(areaTerritoriale.getZonaTerritorio())
        );

    }
    private AreaTerritoriale toAreaTerritoriale(AreaTerritorialeDTO areaTerritoriale) {
        return new AreaTerritoriale(areaTerritoriale.getRegione(),
                areaTerritoriale.getProvincia(),
                areaTerritoriale.getComune(),
                areaTerritoriale.getCap(),
                ZonaTerritorio.valueOf(areaTerritoriale.getZonaTerritorio())
        );

    }
}
