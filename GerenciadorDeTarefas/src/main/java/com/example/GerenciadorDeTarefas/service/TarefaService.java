package com.example.GerenciadorDeTarefas.service;

// Importa a classe TarefaDTO, que é o objeto de transferência de dados para tarefas
import com.example.GerenciadorDeTarefas.dto.TarefaDTO;

// Importa o repositório para acesso aos dados da entidade Tarefa
import com.example.GerenciadorDeTarefas.repository.TarefaRepository;

// Importa a entidade Tarefa
import com.example.GerenciadorDeTarefas.model.Tarefa;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Serviço que contém a lógica para manipulação das tarefas,
 * usando o repositório para operações de banco de dados
 * e o Mapper para converter entre entidades e DTOs.
 */
@Service
public class TarefaService {

    // Declaração do repositório, para acesso aos dados das tarefas no banco
    private final TarefaRepository tarefaRepository;

    // Construtor para injeção do repositório pelo Spring via injeção de dependência
    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    /**
     * Busca todas as tarefas no banco e retorna uma lista de DTOs.
     * Para isso, usa o Mapper para converter as entidades para objetos de transferência.
     */
    public List<TarefaDTO> buscarTodasTarefas() {
        // Busca todas as tarefas do repositório e converte a lista para DTO usando o Mapper
        return Mapper.toDTOList(tarefaRepository.findAll());
    }

    /**
     * Busca uma tarefa pelo identificador.
     * Retorna um Optional que pode conter o DTO da tarefa ou estar vazio caso não exista.
     */
    public Optional<TarefaDTO> buscarPorId(Long id) {
        // Busca a tarefa pelo id e, se encontrada, converte para DTO via Mapper
        return tarefaRepository.findById(id)
                .map(Mapper::toDTO);
    }

    /**
     * Salva uma nova tarefa no banco.
     * Recebe o objeto DTO, converte para entidade para o repositório salvar.
     * Depois converte a entidade salva de volta para DTO para retornar.
     */
    public TarefaDTO salvarTarefa(TarefaDTO dto) {
        dto.setId(null); // força id null para nova entidade
        // Converte DTO para entidade
        Tarefa tarefaEntity = Mapper.toEntity(dto);
        // Salva no banco de dados a entidade convertida
        Tarefa savedEntity = tarefaRepository.save(tarefaEntity);
        // Converte entidade salva para DTO e retorna
        return Mapper.toDTO(savedEntity);
    }

    /**
     * Atualiza uma tarefa já existente identificada pelo id.
     * Modifica os campos da entidade existente com os dados do DTO recebido.
     * Depois salva e retorna o DTO atualizado.
     */
    public TarefaDTO atualizarTarefa(Long id, TarefaDTO dto) {
        // Busca a tarefa pelo id
        Optional<Tarefa> optionalTarefa = tarefaRepository.findById(id);

        // Se não encontrar tarefa, lança exceção para indicar erro
        if (optionalTarefa.isEmpty()) {
            throw new RuntimeException("Tarefa não encontrada");
        }

        // Tarefa existente recuperada para atualização
        Tarefa tarefaExistente = optionalTarefa.get();

        // Atualiza os campos da entidade com os valores do DTO
        tarefaExistente.setTitulo(dto.getTitulo());
        tarefaExistente.setDescricao(dto.getDescricao());
        tarefaExistente.setPrazo(dto.getPrazo());
        tarefaExistente.setConcluida(dto.getConcluida());

        // Salva a entidade atualizada e converte para DTO para retornar
        Tarefa tarefaAtualizada = tarefaRepository.save(tarefaExistente);
        return Mapper.toDTO(tarefaAtualizada);
    }
    /**
     * Exclui uma tarefa pelo seu ID.
     * Se a tarefa não existir, pode lançar uma exceção ou simplesmente prosseguir.
     */
    public void deletarTarefa(Long id) {
        // Verifica se a tarefa existe (opcional, para lançar exceção customizada)
        if (!tarefaRepository.existsById(id)) {
            throw new RuntimeException("Tarefa não encontrada para exclusão");
        }
        // Deleta a tarefa pelo ID
        tarefaRepository.deleteById(id);
    }

}

