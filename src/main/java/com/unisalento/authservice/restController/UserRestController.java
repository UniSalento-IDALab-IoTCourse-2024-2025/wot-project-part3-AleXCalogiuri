package com.unisalento.authservice.restController;

import com.unisalento.authservice.dto.AuthenticationResponseDTO;
import com.unisalento.authservice.dto.LoginDTO;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.exceptions.UserNotFoundException;
import com.unisalento.authservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.swing.text.html.parser.Entity;

@RestController
@RequestMapping("/api/users")
public class UserRestController {

    @Autowired
    UserService userService;

    @RequestMapping(value = "/authenticate", method = RequestMethod.POST)
    public ResponseEntity<?> createAuthenticationToken(@RequestBody LoginDTO loginDTO) {
        AuthenticationResponseDTO authenticationResponseDTO = userService.login(loginDTO);
        return ResponseEntity.ok(authenticationResponseDTO);
    }



    @RequestMapping(value = "/", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getAllUsers() {

        return ResponseEntity.ok(userService.getAllUsers());
    }

    @RequestMapping(value = "/{id}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getUserById(@PathVariable String id) throws UserNotFoundException {
        UserDTO userDTO = userService.getUserById(id);
        return ResponseEntity.ok(userDTO);
    }

    @RequestMapping(value = "/getInfo/{email}", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) throws UserNotFoundException {
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }


    @RequestMapping(value = "/health",method = RequestMethod.GET)
    public ResponseEntity<?> healt(){
        return ResponseEntity.ok("Can get this response");
    }


}
