package com.unisalento.authservice.components;

import com.unisalento.authservice.config.SecurityConfig;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.model.User;
import com.unisalento.authservice.repository.IRoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;



@Component
public class UserUTL {

    @Autowired
    IRoleRepository roleRepository;

    //converte la domain per la dto
    public UserDTO toUserDto(User user){
        return UserDTO.builder()
                .userId(user.getUserId())
                .nome(user.getNome())
                .cognome(user.getCognome())
                .email(user.getEmail())
                .role(user.getRole().getName())
                .password(user.getPassword())
                .build();
    }

    //converte la dto per la domain
    public User toUser(UserDTO userDTO){
        User user = new User();
        user.setNome(userDTO.getNome());
        user.setCognome(userDTO.getCognome());
        if (isValidEmail(userDTO.getEmail())) {
            user.setEmail(userDTO.getEmail());
        } else {
            throw new IllegalArgumentException("Invalid email format");
        }
        user.setPassword(SecurityConfig.passwordEncoder().encode(userDTO.getPassword()));

        return user;
    }


    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email != null && email.matches(emailRegex);
    }

}
