package com.example.GerenciadorDeTarefas.controller;
// Declara o pacote do controlador, que corresponde à pasta onde o arquivo será salvo

import org.springframework.web.bind.annotation.GetMapping;
// Importa a anotação para mapear requisições HTTP GET

import org.springframework.web.bind.annotation.RestController;
// Importa a anotação que indica que essa classe é um controlador REST

import com.example.GerenciadorDeTarefas.service.EmailService;
// Importa o serviço de envio de e-mails para injetar e usar nesta classe

@RestController
// Marca a classe como um controlador REST, habilitando o recebimento de requisições HTTP

public class TestController {
// Define a classe pública que conterá ações para testes variados, como envio de e-mail

    private final EmailService emailService;
    // Declara o serviço de envio de e-mails para uso interno, garantindo a injeção pelo Spring

    public TestController(EmailService emailService) {
        // Construtor para injeção da dependência EmailService via Spring

        this.emailService = emailService;
        // Atribui o serviço injetado à variável da classe para posterior uso
    }

    @GetMapping("/test-email")
    // Mapeia a URL /test-email para que este metodo responda requisições GET

    public String testEmail() {
        // Metodo que dispara um e-mail de teste ao ser acessado via browser ou ferramentas HTTP

        // Chama o metodo da service para enviar e-mail para o endereço informado
        emailService.enviarEmail("rafael.susin@edu.unipar.br", "Teste SendGrid", "Mensagem de teste");

        // Retorna mensagem simples indicando que o e-mail foi disparado
        return "E-mail enviado! Verifique sua caixa de entrada.";
    }
}
