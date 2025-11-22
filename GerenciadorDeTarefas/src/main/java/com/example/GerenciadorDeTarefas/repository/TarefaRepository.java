package com.example.GerenciadorDeTarefas.repository;

// Importa a classe Tarefa que representa a entidade mapeada no banco de dados
import com.example.GerenciadorDeTarefas.model.Tarefa;

// Importa a interface JpaRepository do Spring Data JPA, que provê métodos prontos para operações de banco
import org.springframework.data.jpa.repository.JpaRepository;

// Importa a anotação Repository para marcar esta interface como componente de repositório do Spring
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
// Importa o tipo LocalDateTime para uso no metodo de consulta

import java.util.List;
// Importa a interface List para retorno do metodo customizado

@Repository
// Anota essa interface como um bean do Spring para gerenciamento pelo container
public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
    // Estende JpaRepository especificando a entidade Tarefa e o tipo do ID (Long)
    // Ela herda métodos padrão para CRUD: save, delete, findById, findAll, etc.
    // Não é necessário implementar métodos manualmente, o Spring gera a implementação automaticamente em runtime

    // Metodo customizado para buscar tarefas cujo prazo está entre duas datas e que ainda não foram concluídas
    List<Tarefa> findByPrazoBetweenAndConcluidaFalse(LocalDateTime start, LocalDateTime end);
}
