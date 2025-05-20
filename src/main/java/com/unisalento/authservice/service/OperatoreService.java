package com.unisalento.authservice.service;


import com.unisalento.authservice.components.OperatoreUTL;
import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.model.Operatore;
import com.unisalento.authservice.model.User;
import com.unisalento.authservice.repository.IOperatoreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class OperatoreService {


    private final IOperatoreRepository operatoreRepository;
    private final OperatoreUTL operatoreUTL;
    private final UserService userService;


    public OperatoreService(IOperatoreRepository operatoreRepository, OperatoreUTL operatoreUTL, UserService userService) {
        this.operatoreRepository = operatoreRepository;
        this.operatoreUTL = operatoreUTL;
        this.userService = userService;
    }


    @Transactional
    public OperatoreDTO createOperatore(OperatoreDTO operatoreDTO) {
        //cerca l'utente associato per relazionare l'id
        UserDTO userToRelate = userService.getUserById(operatoreDTO.getUserId());
        //setta il ruolo per l'operatore
        userService.updateUserRole(userToRelate,operatoreDTO.getMansione());

        Operatore operatore = operatoreUTL.toOperatore(operatoreDTO);
        //relaziona l'operatore a userId
        operatore.setUserId(userToRelate.getUserId());
        operatoreRepository.save(operatore);

        //TODO aggiungere notifica a operatore
        return operatoreUTL.toOperatoreDTO(operatore);
    }


}
