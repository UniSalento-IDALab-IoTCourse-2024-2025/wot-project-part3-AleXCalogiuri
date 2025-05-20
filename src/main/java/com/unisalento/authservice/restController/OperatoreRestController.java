package com.unisalento.authservice.restController;

import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.service.OperatoreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users/operatore")
public class OperatoreRestController {

    OperatoreService operatoreService;

    @RequestMapping(value = "/", method = RequestMethod.POST)
    public ResponseEntity<?> addOperatore(@RequestBody OperatoreDTO operatoreDTO) {
        return ResponseEntity.ok().body(operatoreService.createOperatore(operatoreDTO));
    }
}
