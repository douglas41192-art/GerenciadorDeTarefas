package com.example.GerenciadorDeTarefas.scheduling;

// Importa a anotação que permite marcar métodos para serem executados de forma agendada
import org.springframework.scheduling.annotation.Scheduled;

// Importa a anotação que registra essa classe como componente gerenciado pelo Spring
import org.springframework.stereotype.Component;

// Importa a classe para manipulação de data e hora local
import java.time.LocalDateTime;

// Importa o logger para registrar informações e mensagens durante a execução da aplicação
import java.util.logging.Logger;

import java.util.List;
// Importa lista para manipulação de coleções

import com.example.GerenciadorDeTarefas.model.Tarefa;
// Importa a entidade Tarefa para manipulação no serviço

import com.example.GerenciadorDeTarefas.repository.TarefaRepository;
// Importa o repositório de tarefas para consultas ao banco

import com.example.GerenciadorDeTarefas.service.EmailService;

@Component
// Indica que essa classe é um componente Spring, para que o framework gerencie a sua criação e injeção de dependências
public class TarefaAgendada {

    // Cria uma instância de logger para registrar logs relacionados a essa classe
    private static final Logger logger = Logger.getLogger(TarefaAgendada.class.getName());

    // Declara a dependência do serviço de envio de e-mails, para que essa classe possa chamar métodos para enviar notificações
    private final EmailService emailService;

    // Declara a dependência do repositório de tarefas para buscar tarefas no banco
    private final TarefaRepository tarefaRepository;

    // Construtor que injeta o EmailService e o TarefaRepository via injeção de dependência do Spring
    public TarefaAgendada(EmailService emailService, TarefaRepository tarefaRepository) {
        this.emailService = emailService;
        this.tarefaRepository = tarefaRepository;
    }

    // Metodo que executa uma tarefa agendada com delay fixo de 10 minutos após término da última execução
    @Scheduled(fixedDelay = 600000)
    public void enviarNotificacoesTarefasProximas() {
        // Registra o início do processo no log, com data e hora atuais
        logger.info(String.format("Início envio notificações tarefas próximas - %s", LocalDateTime.now()));

        // Busca as tarefas cujo prazo está entre agora e as próximas 24 horas e que ainda não foram concluídas
        List<Tarefa> tarefasProximasDoPrazo = buscarTarefasProximasDoPrazo();

        // Se existirem tarefas próximas, envia notificações
        if (!tarefasProximasDoPrazo.isEmpty()) {
            String emailUsuario = "rafael.susin@edu.unipar.br"; // Exemplo de e-mail do destinatário da notificação

            String assunto = "Lembrete: Tarefas Próximas do Prazo"; // Assunto do e-mail

            StringBuilder mensagemBuilder = new StringBuilder("Você tem as seguintes tarefas próximas do prazo:\n");

            // Adiciona o título de cada tarefa na mensagem
            for (Tarefa tarefa : tarefasProximasDoPrazo) {
                mensagemBuilder.append("- ").append(tarefa.getTitulo()).append("\n");
            }

            String mensagem = mensagemBuilder.toString(); // Corpo da mensagem

            // Chama o serviço de envio de e-mail para mandar a notificação
            emailService.enviarEmail(emailUsuario, assunto, mensagem);
        }

        // Registra o fim do processo no log, com data e hora atuais
        logger.info(String.format("Fim envio notificações tarefas próximas - %s", LocalDateTime.now()));
    }

    // Metodo que busca tarefas com prazo entre agora e daqui a 24h que ainda não foram concluídas
    public List<Tarefa> buscarTarefasProximasDoPrazo() {
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime limite = agora.plusHours(24); // próximo prazo, 24 horas

        // Usa o repositório para buscar tarefas com prazo dentro do intervalo e não concluídas
        return tarefaRepository.findByPrazoBetweenAndConcluidaFalse(agora, limite);
    }

    // Metodo que executa tarefa agendada diariamente à meia-noite, conforme expressão cron
    @Scheduled(cron = "0 0 0 * * ?")
    public void gerarRelatorioDiario() {
        // Log do início da execução
        logger.info(String.format("Início geração relatório diário - %s", LocalDateTime.now()));

        String emailAdmin = "rafael.susin@edu.unipar.br"; // E-mail do destinatário do relatório (exemplo)

        String assunto = "Relatório Diário de Tarefas"; // Assunto do e-mail de relatório

        String mensagem = "Relatório diário gerado. Verifique os detalhes no sistema."; // Corpo do e-mail de relatório

        // Envia o e-mail com o relatório
        emailService.enviarEmail(emailAdmin, assunto, mensagem);

        // Log do fim da execução
        logger.info(String.format("Fim geração relatório diário - %s", LocalDateTime.now()));
    }
}

