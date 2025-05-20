package com.unisalento.authservice.components;


import com.unisalento.authservice.model.Privilege;
import com.unisalento.authservice.model.Role;
import com.unisalento.authservice.repository.IPrivilegeRepository;
import com.unisalento.authservice.repository.IRoleRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

//all'avvio parte e crea i ruoli se non esistono
@Component
public class EventOnStart {
    @Autowired
    private IPrivilegeRepository privilegeRepository;

    @Autowired
    private IRoleRepository roleRepository;
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @EventListener(ContextRefreshedEvent.class)
    public void eventOnStart() {
        Privilege readPrivilege = createPrivilegeIfNotFound("READ_PRIVILEGE");
        Privilege writePrivilege = createPrivilegeIfNotFound("WRITE_PRIVILEGE");

        List<Privilege> adminPrivileges = Arrays.asList(readPrivilege, writePrivilege);

        createRoleIfNotFound("ROLE_ADMIN", adminPrivileges);
        createRoleIfNotFound("ROLE_USER", List.of(readPrivilege));
        createRoleIfNotFound("ROLE_OPERATORE", List.of(readPrivilege));

    }

    private Privilege createPrivilegeIfNotFound(String name){
        Privilege privilege = privilegeRepository.findByName(name);
        if (privilege == null){
            privilege = new Privilege();
            privilege.setName(name);
            privilegeRepository.save(privilege);
        }
        return privilege;
    }

    private Role createRoleIfNotFound(String name, Collection<Privilege> privileges){
        Role role = roleRepository.findByName(name);
        if (role == null){
            role = new Role(name);
            role.setPrivileges(privileges);
            roleRepository.save(role);
        }
        return role;
    }
}

