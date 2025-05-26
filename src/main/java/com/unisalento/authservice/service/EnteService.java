package com.unisalento.authservice.service;

import com.unisalento.authservice.components.OperatoreUTL;
import com.unisalento.authservice.components.UserUTL;
import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.exceptions.UserNotFoundException;
import com.unisalento.authservice.model.Operatore;
import com.unisalento.authservice.model.User;
import com.unisalento.authservice.repository.IOperatoreRepository;
import com.unisalento.authservice.repository.IRoleRepository;
import com.unisalento.authservice.repository.IUserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


//funzionalità utilizzate dall'admin

@Service
public class EnteService {

    private final OperatoreUTL operatoreUTL;
    private final IOperatoreRepository operatoreRepository;
    private final IUserRepository userRepository;
    private final UserService userService; //alcuni metodi usano la classe service perché vi sono più controlli
    private final IRoleRepository roleRepository;
    private final UserUTL userUTL;

    public EnteService(OperatoreUTL operatoreUTL, IOperatoreRepository operatoreRepository, IUserRepository userRepository, UserService userService, IRoleRepository roleRepository, UserUTL userUTL) {
        this.operatoreUTL = operatoreUTL;
        this.operatoreRepository = operatoreRepository;
        this.userRepository = userRepository;
        this.userService = userService;
        this.roleRepository = roleRepository;
        this.userUTL = userUTL;
    }


    //metodi esposti su restcontroller


    public List<UserDTO> createOperatoreAccount(OperatoreDTO operatoreDTO){
        Operatore operatore = operatoreUTL.toOperatore(operatoreDTO);

        //User user = userUTL.toUser(userService.findUserById(operatore.getUserId()));
        User user = userRepository.findById(operatore.getUserId()).get();
        user.setRole(roleRepository.findByName("ROLE_OPERATORE"));
        userRepository.save(user); //TODO qui fa insert invece che update
        operatoreRepository.save(operatore);


        return userService.getAllUsers();
    }



    public void deleteOperatoreAccount(OperatoreDTO operatoreDTO){
        operatoreRepository.deleteById(operatoreDTO.getOperatoreId());
        User user= userUTL.toUser(userService.findUserById(operatoreDTO.getUserId()));

        user.setRole(roleRepository.findByName("ROLE_USER"));
        userRepository.save(user);
    }

    public void deleteUserAccount(String userId){
        userRepository.deleteById(userId);
    }
}
