package com.unisalento.authservice.components;

import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.model.Operatore;
import com.unisalento.authservice.model.customObjects.MansioneOperatore;
import org.springframework.stereotype.Component;

@Component
public class OperatoreUTL {


    public OperatoreDTO toOperatoreDTO(Operatore operatore){
        return OperatoreDTO.builder()
                .userId(operatore.getUserId())
                .enteId(operatore.getEnteId())
                .emailAziendale(operatore.getEmailAziendale())
                .mansione(String.valueOf(operatore.getMansione()))
                .build();
    }

    public Operatore toOperatore(OperatoreDTO operatoreDTO){
        return Operatore.builder()
                .userId(operatoreDTO.getUserId())
                .enteId(operatoreDTO.getEnteId())
                .emailAziendale(operatoreDTO.getEmailAziendale())
                .mansione(MansioneOperatore.valueOf(operatoreDTO.getMansione()))
                .build();
    }
}
