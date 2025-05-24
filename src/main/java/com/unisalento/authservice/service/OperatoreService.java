package com.unisalento.authservice.service;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.unisalento.authservice.components.OperatoreUTL;
import com.unisalento.authservice.config.RabbitConfig;
import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.model.Operatore;
import com.unisalento.authservice.model.User;
import com.unisalento.authservice.repository.IOperatoreRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class OperatoreService {


    @Autowired
    private ObjectMapper jacksonObjectMapper;

    @Autowired
    RabbitTemplate rabbitTemplate;




    private final IOperatoreRepository operatoreRepository;
    private final OperatoreUTL operatoreUTL;
    private final UserService userService;


    public OperatoreService(IOperatoreRepository operatoreRepository, OperatoreUTL operatoreUTL, UserService userService) {
        this.operatoreRepository = operatoreRepository;
        this.operatoreUTL = operatoreUTL;
        this.userService = userService;
    }


    //non salva nulla, manda una richiesta con protocollo amqtp

    public OperatoreDTO createOperatore(OperatoreDTO operatoreDTO) throws JsonProcessingException {
        //cerca l'utente associato per relazionare l'id
        UserDTO userToRelate = userService.getUserById(operatoreDTO.getUserId());
        //setta il ruolo per l'operatore
       // userService.updateUserRole(userToRelate,"ROLE_OPERATORE");

        Operatore operatore = operatoreUTL.toOperatore(operatoreDTO);
        //relaziona l'operatore a userId
        operatore.setUserId(userToRelate.getUserId());
        //operatoreRepository.save(operatore);

        String message = jacksonObjectMapper.writeValueAsString(operatoreDTO);
        rabbitTemplate.convertAndSend(RabbitConfig.ADD_OPERATORE, message);

        return operatoreUTL.toOperatoreDTO(operatore);
    }


}
