package com.unisalento.authservice.model;

import com.unisalento.authservice.model.customObjects.AreaTerritoriale;
import com.unisalento.authservice.model.customObjects.TipologiaEnte;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ente {
    @Id
    private String enteId;

    @Field("nomeEnte")
    private String nomeEnte;
    @Field("tipoEnte")
    private TipologiaEnte tipologiaEnte;

    @Field("area_di_gestione")
    private AreaTerritoriale areaGestita;
}
