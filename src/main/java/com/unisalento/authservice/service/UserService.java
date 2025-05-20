package com.unisalento.authservice.service;


import com.unisalento.authservice.components.UserUTL;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.exceptions.UserNotFoundException;
import com.unisalento.authservice.model.User;
import com.unisalento.authservice.repository.IUserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final IUserRepository userRepository;
    private final UserUTL userUtl;

    public UserService(IUserRepository userRepository, UserUTL userUtl) {
        this.userRepository = userRepository;
        this.userUtl = userUtl;
    }


    /**
     * @param userId
     * @return userDTO
     */
    public UserDTO getUserById(String userId) {

        Optional<User> user = userRepository.findById(userId);
        if(user.isPresent()) {
            throw new UserNotFoundException("Utente non trovato");
        }

        return userUtl.toUserDto(user.get());
    }


    /**
     * @param email
     * @return userDTO
     */
    public UserDTO getUserByEmail(String email) {

        Optional<User> user = userRepository.findByEmail(email);
        if(user.isPresent()) {
            throw new UserNotFoundException("Utente non trovato");
        }

        return userUtl.toUserDto(user.get());
    }


    /**
     * @return List<UserDTO></>
     */
    public List<UserDTO> getAllUsers(){
        List<User> users = userRepository.findAll();
        List<UserDTO> userDTOs = new ArrayList<>();

        for (User user : users) {
            UserDTO userDTO = userUtl.toUserDto(user);
            userDTOs.add(userDTO);
        }

        return userDTOs;
    }




}
