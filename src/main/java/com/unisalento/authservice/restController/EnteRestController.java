package com.unisalento.authservice.restController;

import com.unisalento.authservice.dto.EnteDTO;
import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.dto.UserDTO;

import com.unisalento.authservice.exceptions.EnteNotFoundException;
import com.unisalento.authservice.exceptions.UserNotFoundException;
import com.unisalento.authservice.service.EnteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api/ente")
public class EnteRestController {
    @Autowired
    EnteService enteService;


    @RequestMapping(value = "/",method = RequestMethod.GET)
    public ResponseEntity<?> findEnteById(String idEnte){
        try {
            return new ResponseEntity<>(enteService.findEnteById(idEnte), HttpStatus.OK);
        }catch (EnteNotFoundException efe){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public ResponseEntity<?> addNewOperatore(@RequestBody OperatoreDTO operatoreDTO){
        List<UserDTO> response = enteService.createOperatoreAccount(operatoreDTO);
        try{
            return ResponseEntity.ok(response);
        }catch(UserNotFoundException unfe){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }

    @RequestMapping(value = "/add-ente",method = RequestMethod.POST)
    public ResponseEntity<?> addNewEnte(@RequestBody EnteDTO enteDTO){
        try {
            EnteDTO response = enteService.addEnte(enteDTO);
            return ResponseEntity.ok(response);
        }catch (RuntimeException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.BAD_REQUEST);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @RequestMapping(value = "/deleteOperatore",method = RequestMethod.DELETE)
    public ResponseEntity<?> deleteOperatore(@RequestBody OperatoreDTO operatoreDTO){
        enteService.deleteOperatoreAccount(operatoreDTO);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @RequestMapping(value = "/deleteUser/{id}",method = RequestMethod.DELETE)
    public ResponseEntity<?> deleteUser(@PathVariable String id){
        enteService.deleteUserAccount(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @RequestMapping(value = "/find-all-ente",method = RequestMethod.GET)
    public ResponseEntity<?> getAllEnte() throws EnteNotFoundException {
        try{
            List<EnteDTO> response = enteService.getAllEnte();
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (EnteNotFoundException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }


}
