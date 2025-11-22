package com.example.GerenciadorDeTarefas.service;

// Importa todas as classes da biblioteca SendGrid necessárias para construir e enviar e-mails
import com.sendgrid.SendGrid; // cliente SendGrid
import com.sendgrid.Request;  // para construir a requisição
import com.sendgrid.Response; // para receber a resposta da API
import com.sendgrid.Method;   // enum dos métodos HTTP
import com.sendgrid.helpers.mail.Mail;      // helper para montar o mail
import com.sendgrid.helpers.mail.objects.Email;   // helper para email remetente/destinatário
import com.sendgrid.helpers.mail.objects.Content; // helper para o conteúdo do email


import org.springframework.beans.factory.annotation.Value;
// Importa a anotação Spring que permite injetar valores dos arquivos de configuração (application.properties)

import org.springframework.stereotype.Service;
// Importa a anotação que designa essa classe como um serviço gerenciado pelo Spring

import java.io.IOException;
// Importa para tratamento de exceções relacionadas a entrada/saída

import java.util.logging.Logger;
// Importa a classe para registros de logs no console ou arquivo

@Service
// Designa a classe EmailService como um serviço Spring, fazendo com que ela seja detectada e gerenciada automaticamente

public class EmailService {
// Declaração da classe pública responsável por enviar e-mails via SendGrid

    private final SendGrid sendGrid;
    // Instância do cliente SendGrid que será usada para comunicação com a API externa

    @Value("${spring.sendgrid.from-email}")
    // Injeção do remetente de e-mail definido no arquivo de propriedades

    private String fromEmail;
    // Variável que armazena o endereço de e-mail remetente

    private static final Logger logger = Logger.getLogger(EmailService.class.getName());
    // Instância do logger para registrar informações e erros de envio de e-mails

    public EmailService(SendGrid sendGrid) {
        // Construtor que recebe e injeta o cliente SendGrid via dependency injection do Spring

        this.sendGrid = sendGrid;
        // Inicializa o cliente SendGrid da classe com o objeto fornecido
    }

    // Metodo público para enviar e-mails
    public void enviarEmail(String toEmail, String subject, String body) {
        // Recebe os parâmetros: e-mail destinatário, assunto e corpo do e-mail

        Email from = new Email(fromEmail);
        // Cria objeto remetente para o e-mail, utilizando o endereço injetado

        Email to = new Email(toEmail);
        // Cria objeto destinatário com o e-mail passado no parâmetro

        Content content = new Content("text/plain", body);
        // Define o conteúdo do e-mail em texto puro com o corpo passado

        Mail mail = new Mail(from, subject, to, content);
        // Cria o e-mail completo para envio com remetente, assunto, destinatário e conteúdo

        Request request = new Request();
        // Inicializa um objeto Request que representa o pedido HTTP para a API SendGrid

        try {
            request.setMethod(Method.POST);
            // Define o metodo HTTP da requisição como POST

            request.setEndpoint("mail/send");
            // Define a URL da API SendGrid para envio de e-mails

            request.setBody(mail.build());
            // Constrói o corpo da requisição com os dados do e-mail

            Response response = sendGrid.api(request);
            // Executa a chamada HTTP para enviar o e-mail via SendGrid e obtém a resposta

            logger.info("Status envio email: " + response.getStatusCode());
            // Registra no log o código de status da resposta para monitoramento
        } catch (IOException e) {
            logger.severe("Erro ao enviar email: " + e.getMessage());
            // Em caso de erro na comunicação com a API, registra o erro detalhado no log
        }
    }
}
