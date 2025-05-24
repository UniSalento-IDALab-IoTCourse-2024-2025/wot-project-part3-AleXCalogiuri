package com.unisalento.authservice.restController;

import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.dto.UserDTO;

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


    @RequestMapping(value = "/add",method = RequestMethod.POST)
    public ResponseEntity<?> addNewOperatore(@RequestBody OperatoreDTO operatoreDTO){
        List<UserDTO> response = enteService.createOperatoreAccount(operatoreDTO);

        if (!response.isEmpty()) {
            return ResponseEntity.ok(response);
        }else {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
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


}
