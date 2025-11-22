package com.example.GerenciadorDeTarefas.dto;
// Define o pacote onde a classe está, organizando o projeto.
// "model.dto" é a pasta onde ficam as classes DTO, separadas das entidades JPA.

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
// Importa a classe usada para representar data e hora.
// Utilizada para o campo "prazo" na tarefa.

public class TarefaDTO {
// Declara a classe pública chamada TarefaDTO, que é um objeto simples para transferir dados da tarefa.

    // Anotação para Jackson que define o acesso do campo no JSON.
    // Access.READ_ONLY significa que o campo será serializado (aparecerá na resposta JSON),
    // mas será ignorado na desserialização (não será esperado no corpo da requisição).
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)

    // Anotação do Swagger/OpenAPI que informa que o campo é somente leitura na documentação da API.
    // Isso faz com que o Swagger não exiba o campo `id` para ser preenchido em operações de entrada,
    // mas ele aparece na resposta.
    @Schema(description = "Identificador único da tarefa", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;
    // Campo privado que guarda o identificador único da tarefa.
    // Usamos Long porque o id pode ser um número grande.

    private String titulo;
    // Campo privado para guardar o título da tarefa, que é um texto.

    private String descricao;
    // Campo privado para a descrição detalhada da tarefa, também texto.

    private Boolean concluida;
    // Campo que indica se a tarefa foi concluída: verdadeiro ou falso.

    private LocalDateTime prazo;
    // Campo para armazenar data e hora do prazo para completar a tarefa.

    // Getters e setters abaixo servem para acessar e alterar os valores dos campos acima.

    public Long getId() { return id; }
    // Metodo público para obter o valor do id da tarefa.

    public void setId(Long id) { this.id = id; }
    // Metodo público para definir o valor do id da tarefa.

    public String getTitulo() { return titulo; }
    // Metodo para obter o título da tarefa.

    public void setTitulo(String titulo) { this.titulo = titulo; }
    // Metodo para definir ou alterar o título da tarefa.

    public String getDescricao() { return descricao; }
    // Metodo para ler a descrição da tarefa.

    public void setDescricao(String descricao) { this.descricao = descricao; }
    // Metodo para mudar a descrição da tarefa.

    public Boolean getConcluida() { return concluida; }
    // Metodo para saber se a tarefa está concluída.

    public void setConcluida(Boolean concluida) { this.concluida = concluida; }
    // Metodo para marcar a tarefa como concluída ou não.

    public LocalDateTime getPrazo() { return prazo; }
    // Metodo que retorna o prazo da tarefa (data e hora).

    public void setPrazo(LocalDateTime prazo) { this.prazo = prazo; }
    // Metodo para definir ou mudar o prazo da tarefa.
}
