package com.unisalento.authservice.components;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.unisalento.authservice.config.RabbitConfig;
import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.model.User;
import com.unisalento.authservice.repository.IRoleRepository;
import com.unisalento.authservice.repository.IUserRepository;
import com.unisalento.authservice.service.EnteService;
import com.unisalento.authservice.service.OperatoreService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class MessageListener {

    @Autowired
    IUserRepository userRepository;

    @Autowired
    OperatoreService operatoreService;

    @Autowired
    EnteService enteService;

    private final ObjectMapper jacksonObjectMapper;

    @Autowired
    private IRoleRepository roleRepository;

    public MessageListener(ObjectMapper jacksonObjectMapper) {
        this.jacksonObjectMapper = jacksonObjectMapper;
    }

    @RabbitListener(queues = RabbitConfig.QUEUE_NAME)
    public void receiveMessage(String message){
        Optional<User> user = userRepository.findById(message);
        if(user.isPresent()){
            System.out.println(message);
        }
    }


}
