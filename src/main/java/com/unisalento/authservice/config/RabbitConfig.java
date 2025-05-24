package com.unisalento.authservice.config;


import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String QUEUE_NAME = "simple-queue";
    public static final String ADD_ENTE = "add-ente";
    public static final String ADD_OPERATORE = "addnew-operatore";
    public static final String UPDATE_USER = "updateUser";
    public static final String UPDATE_ID = "updateId";

    @Bean
    public Queue simpleQueue() {
        return new Queue(QUEUE_NAME, false); // false = non persistente
    }


    @Bean
    public Queue addnewEnte() {
        return new Queue(ADD_ENTE, false);
    }


    @Bean
    public Queue addnewArtist() {
        return new Queue(ADD_OPERATORE, false);
    }



    @Bean
    public Queue updateUser() {
        return new Queue(UPDATE_USER, false);
    }

    @Bean
    public Queue updateId() {
        return new Queue(UPDATE_ID, false);
    }

}
