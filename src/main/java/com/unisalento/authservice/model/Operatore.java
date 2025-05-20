package com.unisalento.authservice.model;

import com.unisalento.authservice.model.customObjects.MansioneOperatore;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Field;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Operatore {
    @Id
    private String operatoreId;

    @Field("userIdAssociato")
    private String userId;
    @Field("emailAzienda")
    private String emailAziendale;
    @Field("mansione")
    private MansioneOperatore mansione;

    @Field("enteAssunto")
    private String enteId;
}
