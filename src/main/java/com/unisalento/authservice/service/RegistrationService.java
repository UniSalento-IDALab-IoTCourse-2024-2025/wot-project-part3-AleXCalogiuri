package com.unisalento.authservice.service;

import com.unisalento.authservice.components.UserUTL;
import com.unisalento.authservice.dto.RegistrationResponseDTO;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.model.User;
import com.unisalento.authservice.repository.IRoleRepository;
import com.unisalento.authservice.repository.IUserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistrationService {
    private final IUserRepository userRepository;
    private final UserUTL userUTL;
    private final IRoleRepository roleRepository;

    //depency injection
    public RegistrationService(IUserRepository userRepository, UserUTL userUTL, IRoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.userUTL = userUTL;
        this.roleRepository = roleRepository;
    }


    /**
     * @param userDTO
     * @return registrationResultDTO
     */
    public RegistrationResponseDTO addUser(UserDTO userDTO){
        RegistrationResponseDTO registrationResultDTO = new RegistrationResponseDTO();
        Optional<User> exsitingUser = userRepository.findByEmail(userDTO.getEmail());

        if (exsitingUser.isPresent()) {
            registrationResultDTO.setResult(RegistrationResponseDTO.EMAIL_ALREADY_EXISTS);
            registrationResultDTO.setMessage("Email already exists");
            return registrationResultDTO;
        }

        User user = userUTL.toUser(userDTO);
        List<User> users = userRepository.findAll();
        user.setRole(roleRepository.findByName("ROLE_USER"));
        //il primo utente creato sarà l'admin
        if (users.isEmpty()) {
            user.setRole(roleRepository.findByName("ROLE_ADMIN"));
        }
        user = userRepository.save(user);
        userDTO.setUserId(user.getUserId());

        registrationResultDTO.setResult(RegistrationResponseDTO.OK);
        registrationResultDTO.setMessage("Registrazione effettuata!");
        registrationResultDTO.setUser(userDTO);

        if (userDTO.isOperatoreSetted()){
            //TODO manda notifica all'admin
        }
        return registrationResultDTO;

    }


}
