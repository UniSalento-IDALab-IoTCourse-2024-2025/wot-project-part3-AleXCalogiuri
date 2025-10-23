package com.unisalento.authservice.restController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.service.OperatoreService;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RolesAllowed("ROLE_OPERATORE")
@RequestMapping("/api/users/operatore")
public class OperatoreRestController {

    @Autowired
    OperatoreService operatoreService;

    @RequestMapping(value = "/", method = RequestMethod.POST)
    public ResponseEntity<?> addOperatore(@RequestBody OperatoreDTO operatoreDTO) throws JsonProcessingException {
        return ResponseEntity.ok().body(operatoreService.createOperatore(operatoreDTO));
    }


}
