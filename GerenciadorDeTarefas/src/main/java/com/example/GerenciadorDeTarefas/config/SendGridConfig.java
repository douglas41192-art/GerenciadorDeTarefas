package com.example.GerenciadorDeTarefas.config;
// Declaração do pacote padrão onde esta classe está localizada. A pasta do arquivo deve seguir essa estrutura.

import com.sendgrid.SendGrid;
// Importa a classe SendGrid da biblioteca oficial para permitir a criação do cliente da API SendGrid.

import org.springframework.beans.factory.annotation.Value;
// Importa a anotação @Value do Spring para injetar valores de propriedades externas (application.properties).

import org.springframework.context.annotation.Bean;
// Importa a anotação @Bean que marca um metodo que retorna um objeto gerenciado pelo Spring (um bean).

import org.springframework.context.annotation.Configuration;
// Importa a anotação @Configuration que indica que esta classe contém definições de beans e configurações do Spring.

@Configuration
// Marca esta classe como uma classe de configuração do Spring, responsável por definir configurações e beans que serão gerenciados pelo container Spring.

public class SendGridConfig {
// Declaração da classe pública SendGridConfig, que será responsável por configurar o cliente SendGrid na aplicação.

    @Value("${spring.sendgrid.api-key}")
    // Injeta o valor da propriedade 'spring.sendgrid.api-key' a partir do arquivo application.properties nesta variável.

    private String apiKey;
    // Variável privada que armazenará a chave API para autenticação na API SendGrid.

    @Bean
    // Indica para o Spring que este metodo retorna um bean que será gerenciado e pode ser injetado em outras partes do sistema.

    public SendGrid sendGrid() {
        // Metodo que retorna uma instância do cliente SendGrid configurado com a chave API.

        return new SendGrid(apiKey);
        // Cria e retorna um novo objeto SendGrid, utilizando a chave API injetada para autenticar chamadas à API SendGrid.
    }
}

