package com.unisalento.authservice.service;


import com.unisalento.authservice.components.UserUTL;
import com.unisalento.authservice.dto.AuthenticationResponseDTO;
import com.unisalento.authservice.dto.LoginDTO;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.exceptions.UserNotFoundException;
import com.unisalento.authservice.model.User;
import com.unisalento.authservice.repository.IRoleRepository;
import com.unisalento.authservice.repository.IUserRepository;
import com.unisalento.authservice.security.JwtUtilities;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class UserService {

    private final IUserRepository userRepository;
    private final UserUTL userUtl;
    private final IRoleRepository roleRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtilities jwtUtilities;

    public UserService(IUserRepository userRepository, UserUTL userUtl, IRoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.userUtl = userUtl;
        this.roleRepository = roleRepository;
    }


    /**
     * @param userId
     * @return userDTO
     */
    public UserDTO getUserById(String userId) {

        Optional<User> user = userRepository.findById(userId);
        if(user.isEmpty()) {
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
        if(user.isEmpty()) {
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


    public AuthenticationResponseDTO login(LoginDTO loginDTO){
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginDTO.getEmail(),
                            loginDTO.getPassword()
                    )
            );
            Optional<User> user = userRepository.findByEmail(authentication.getName());
            if (user.isEmpty()) {
                throw new UsernameNotFoundException(loginDTO.getEmail());
            }
            SecurityContextHolder.getContext().setAuthentication(authentication);
            Map<String, Object> claims = new HashMap<>();
            User us = user.get();
            claims.put("userId", us.getUserId());

            String role = us.getRole().getName();

            final String jwt = jwtUtilities.generateToken(us.getEmail(), claims);
            return new AuthenticationResponseDTO(jwt, role, AuthenticationResponseDTO.LOGIN_OK);
        }catch (BadCredentialsException badCredentialsException){
            return new AuthenticationResponseDTO("", "", AuthenticationResponseDTO.BAD_CREDENTIALS);
        }
    }


    public UserDTO updateUserRole(UserDTO userDTO, String roleName){
        User user = userUtl.toUser(userDTO);
        user.setRole(roleRepository.findByName(roleName));
        userRepository.save(user);
        return userUtl.toUserDto(user);
    }



    //add ente scoppia qui
    public UserDTO findUserById(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(UserNotFoundException::new);
        return userUtl.toUserDto(user);
    }






}
