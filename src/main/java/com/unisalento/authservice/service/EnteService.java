package com.unisalento.authservice.service;

import com.unisalento.authservice.components.EnteUTL;
import com.unisalento.authservice.components.OperatoreUTL;
import com.unisalento.authservice.components.UserUTL;
import com.unisalento.authservice.dto.EnteDTO;
import com.unisalento.authservice.dto.OperatoreDTO;
import com.unisalento.authservice.dto.UserDTO;
import com.unisalento.authservice.exceptions.EnteNotFoundException;

import com.unisalento.authservice.exceptions.UserNotFoundException;
import com.unisalento.authservice.model.Ente;
import com.unisalento.authservice.model.Operatore;
import com.unisalento.authservice.model.User;
import com.unisalento.authservice.model.customObjects.MansioneOperatore;
import com.unisalento.authservice.repository.IEnteRepository;
import com.unisalento.authservice.repository.IOperatoreRepository;
import com.unisalento.authservice.repository.IRoleRepository;
import com.unisalento.authservice.repository.IUserRepository;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;



//funzionalità utilizzate dall'admin

@Service
public class EnteService {

    private final OperatoreUTL operatoreUTL;
    private final IOperatoreRepository operatoreRepository;
    private final IUserRepository userRepository;
    private final IEnteRepository enteRepository;

    private final UserService userService; //alcuni metodi usano la classe service perché vi sono più controlli
    private final IRoleRepository roleRepository;
    private final UserUTL userUTL;
    private final EnteUTL enteUTL;


    public EnteService(OperatoreUTL operatoreUTL,
                       IOperatoreRepository operatoreRepository,
                       IUserRepository userRepository,
                       UserService userService,
                       IRoleRepository roleRepository,
                       UserUTL userUTL,
                       EnteUTL enteUTL,
                       IEnteRepository enteRepository)
    {
        this.operatoreUTL = operatoreUTL;
        this.operatoreRepository = operatoreRepository;
        this.userRepository = userRepository;
        this.userService = userService;
        this.roleRepository = roleRepository;
        this.userUTL = userUTL;
        this.enteUTL = enteUTL;
        this.enteRepository = enteRepository;
    }


    //metodi esposti su restcontroller


    public List<UserDTO> createOperatoreAccount(OperatoreDTO operatoreDTO){
        Operatore operatore = operatoreUTL.toOperatore(operatoreDTO);


        User user = userRepository.findById(operatore.getUserId()).orElseThrow(UserNotFoundException::new);
        if(Objects.equals(operatoreDTO.getMansione(), String.valueOf(MansioneOperatore.SUPERVISOR))){

            user.setRole(roleRepository.findByName("ROLE_ADMIN"));
        }else {
            user.setRole(roleRepository.findByName("ROLE_OPERATORE"));
        }
        userRepository.save(user);
        operatoreRepository.save(operatore);


        return userService.getAllUsers();
    }



    public EnteDTO addEnte(EnteDTO enteDTO){
        Ente enteToAdd = enteUTL.toEnte(enteDTO);

        //controlla se esiste già l'ente
        if (enteRepository.existsByNomeEnte(enteToAdd.getNomeEnte())) {
            throw new RuntimeException("Esiste già un ente con il nome inserito");
        }



        enteRepository.save(enteToAdd);
        return enteDTO;
    }


    public EnteDTO findEnteById(String enteID) throws EnteNotFoundException {
       Ente enteFounded = enteRepository.findById(enteID)
               .orElseThrow(EnteNotFoundException::new);

       return enteUTL.toEnteDTO(enteFounded);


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

    public List<EnteDTO> getAllEnte() throws EnteNotFoundException {
        List<Ente> enteList = enteRepository.findAll();
        List<EnteDTO> enteDTOList = new ArrayList<>();
        for(Ente e : enteList){
            EnteDTO enteDTO = EnteDTO.builder()
                    .nomeEnte(e.getNomeEnte())
                    .enteId(e.getEnteId())
                    .build();
            enteDTOList.add(enteDTO);
        }
        if (enteDTOList.isEmpty()){
            throw new EnteNotFoundException("Non ci sono enti presenti nel sistema");
        }

        return enteDTOList;
    }
}
