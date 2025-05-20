package com.unisalento.authservice.service;

import com.unisalento.authservice.model.User;
import com.unisalento.authservice.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    IUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Optional<User> user = userRepository.findByEmail(email);

        if(user.isEmpty()) {
            throw new UsernameNotFoundException(email);
        }
        User utenteCaricato = user.get();

        return org.springframework.security.core.userdetails
                .User
                .withUsername(utenteCaricato.getEmail())
                .password(utenteCaricato.getPassword())
                .roles(utenteCaricato.getRole().getName().substring(5))
                .build();
    }

}
