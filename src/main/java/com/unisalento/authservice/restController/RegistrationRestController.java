package com.unisalento.authservice.restController;


import com.unisalento.authservice.dto.RegistrationResponseDTO;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/signup")
public class RegistrationRestController {


    @Autowired
    RegistrationService registrationService;


    @RequestMapping(value = "/",method = RequestMethod.POST)
    public ResponseEntity<?> registerUser(@RequestBody  UserDTO userDTO) {
        RegistrationResponseDTO nuovoUtente= registrationService.addUser(userDTO);
        return new ResponseEntity<>(nuovoUtente, HttpStatus.CREATED);
    }


}
