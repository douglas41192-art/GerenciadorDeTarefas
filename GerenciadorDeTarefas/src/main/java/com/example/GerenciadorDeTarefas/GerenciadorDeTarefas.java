package com.example.GerenciadorDeTarefas;
// Declara o pacote principal onde a classe da aplicação está localizada

import org.springframework.boot.SpringApplication;
// Importa a classe utilitária para inicializar a aplicação Spring Boot

import org.springframework.boot.autoconfigure.SpringBootApplication;
// Importa a anotação que indica a classe principal da aplicação e habilita várias configurações automáticas do Spring Boot

import org.springframework.scheduling.annotation.EnableScheduling;
// Importa a anotação que habilita o suporte para executar tarefas agendadas (@Scheduled) dentro da aplicação

@SpringBootApplication
// Marca essa classe como a aplicação principal Spring Boot, habilitando auto-configurações

@EnableScheduling
// Ativa o suporte a agendamento de tarefas. Sem isso, métodos anotados com @Scheduled não serão executados.

public class GerenciadorDeTarefas {
// Define a classe principal da aplicação, que será o ponto de entrada.

    public static void main(String[] args) {
        // Metodo principal que inicia a aplicação Java

        SpringApplication.run(GerenciadorDeTarefas.class, args);
        // Inicializa o contexto Spring, carregando configurações e componentes da aplicação
    }
}
