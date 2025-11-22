// Define o pacote onde esta classe está localizada para organização do projeto
package com.example.GerenciadorDeTarefas.controller;

// Importa o DTO da tarefa que será usado para receber e enviar dados via API
import com.example.GerenciadorDeTarefas.dto.TarefaDTO;

// Importa o serviço responsável pela lógica das tarefas
import com.example.GerenciadorDeTarefas.service.TarefaService;

// Importações para documentação Swagger/OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;

// Importa as classes do Spring para controle de requisições HTTP e respostas e para trabalhar com listas
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

// Marca este controlador REST com a tag "Tarefas" para documentação Swagger
@Tag(name = "Tarefas", description = "Gerenciamento das tarefas na aplicação")

// Marca essa classe como controlador REST onde os métodos retornam objetos JSON
@RestController

// Define a URL base para todos os endpoints definidos neste controlador
@RequestMapping("/api/tarefas")
public class TarefaController {

    // Declara o serviço que contém a lógica para manipular tarefas
    private final TarefaService tarefaService;

    // Construtor para injetar o serviço via Spring (injeção de dependência)
    public TarefaController(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    // Descreve operação para criar uma nova tarefa usando DTO
    @Operation(
            summary = "Cria uma nova tarefa",
            description = "Cria uma nova tarefa com título, descrição e status de conclusão",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Tarefa criada com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TarefaDTO.class))),
                    @ApiResponse(responseCode = "400", description = "Requisição inválida")
            }
    )
    // Endpoint POST para criar tarefa via DTO
    @PostMapping
    public ResponseEntity<TarefaDTO> criarTarefa(
            @RequestBody(description = "Objeto JSON com dados da nova tarefa", required = true) @org.springframework.web.bind.annotation.RequestBody TarefaDTO tarefaDTO) {
        // Salva a tarefa usando o serviço e retorna resposta com DTO criado
        TarefaDTO novaTarefa = tarefaService.salvarTarefa(tarefaDTO);
        return ResponseEntity.ok(novaTarefa);
    }

    // Descreve operação para listar todas as tarefas
    @Operation(
            summary = "Lista todas as tarefas",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Lista de tarefas retornada com sucesso")
            }
    )
    // Endpoint GET para retornar lista de tarefas como DTOs
    @GetMapping
    public ResponseEntity<List<TarefaDTO>> listarTarefas() {
        // Busca todas tarefas e retorna lista de DTOs
        return ResponseEntity.ok(tarefaService.buscarTodasTarefas());
    }

    // Descreve endpoint para buscar tarefa por ID com DTO
    @Operation(
            summary = "Busca tarefa por ID",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Tarefa encontrada",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TarefaDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
            }
    )
    // Endpoint GET para buscar tarefa pelo ID e retornar DTO
    @GetMapping("/{id}")
    public ResponseEntity<TarefaDTO> buscarTarefaPorId(
            @Parameter(description = "ID da tarefa a ser buscada", required = true) @PathVariable Long id) {
        // Busca tarefa e mapeia Optional para ResponseEntity
        return tarefaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Descreve operação para atualizar tarefa existente usando DTO
    @Operation(
            summary = "Atualiza uma tarefa existente",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Tarefa atualizada com sucesso",
                            content = @Content(mediaType = "application/json", schema = @Schema(implementation = TarefaDTO.class))),
                    @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
            }
    )
    // Endpoint PUT para atualizar tarefa pelo ID com dados no DTO
    @PutMapping("/{id}")
    public ResponseEntity<TarefaDTO> atualizarTarefa(
            @Parameter(description = "ID da tarefa a ser atualizada", required = true) @PathVariable Long id,
            @RequestBody(description = "Objeto JSON com os novos dados da tarefa", required = true) @org.springframework.web.bind.annotation.RequestBody TarefaDTO tarefaDTO) {
        try {
            // Atualiza tarefa e retorna DTO atualizado
            TarefaDTO atualizada = tarefaService.atualizarTarefa(id, tarefaDTO);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            // Caso tarefa não encontrada, retorna 404
            return ResponseEntity.notFound().build();
        }
    }

    // Descreve operação para deletar tarefa pelo ID
    @Operation(
            summary = "Deleta uma tarefa pelo ID",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Tarefa deletada com sucesso"),
                    @ApiResponse(responseCode = "404", description = "Tarefa não encontrada")
            }
    )
    // Endpoint DELETE para apagar tarefa com ID informado
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTarefa(
            @Parameter(description = "ID da tarefa a ser deletada", required = true) @PathVariable Long id) {
        // Executa exclusão no serviço
        tarefaService.deletarTarefa(id);
        // Retorna status 204 indicando exclusão sem conteúdo
        return ResponseEntity.noContent().build();
    }
}
