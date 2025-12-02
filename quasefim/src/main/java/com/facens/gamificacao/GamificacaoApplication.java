package com.facens.gamificacao;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;

@SpringBootApplication
@EnableRabbit
public class GamificacaoApplication {
    public static void main(String[] args) {
        SpringApplication.run(GamificacaoApplication.class, args);
    }
}
