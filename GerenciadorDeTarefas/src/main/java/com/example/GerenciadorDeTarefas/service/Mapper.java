package com.example.GerenciadorDeTarefas.service;
// Define o pacote onde essa classe está localizada, dentro do serviço, na pasta mapper.
// Essa organização é para separar a lógica de conversão entre entidades e DTOs.

import com.example.GerenciadorDeTarefas.model.Tarefa;
import com.example.GerenciadorDeTarefas.dto.TarefaDTO;
import com.example.GerenciadorDeTarefas.model.Usuario;
import com.example.GerenciadorDeTarefas.dto.UsuarioDTO;

import java.util.List;
import java.util.stream.Collectors;
// Importa listas e a API de streams do Java para converter listas de entidades para listas de DTOs

public class Mapper {
    // Classe utilitária que possui métodos estáticos para fazer conversão entre Entidade e DTO para as classes Tarefa e Usuario

    // Tarefa

    public static TarefaDTO toDTO(Tarefa tarefa) {
        // Metodo que recebe uma entidade Tarefa e retorna o correspondente DTO
        if (tarefa == null) return null; // Se o objeto for nulo, retorne nulo para evitar erro
        TarefaDTO dto = new TarefaDTO(); // Cria uma nova instância do DTO
        dto.setId(tarefa.getId()); // Copia o id da entidade para o DTO
        dto.setTitulo(tarefa.getTitulo()); // Copia o título
        dto.setDescricao(tarefa.getDescricao()); // Copia a descrição
        dto.setConcluida(tarefa.getConcluida()); // Copia o status concluída
        dto.setPrazo(tarefa.getPrazo()); // Copia a data e horário do prazo
        return dto; // Retorna o DTO preenchido
    }

    public static Tarefa toEntity(TarefaDTO dto) {
        // Metodo que recebe um DTO e converte para a entidade Tarefa
        if (dto == null) return null; // Retorna nulo se o DTO for nulo
        Tarefa tarefa = new Tarefa(); // Cria uma nova instância da entidade
        tarefa.setId(dto.getId()); // Define o id da entidade com base no DTO
        tarefa.setTitulo(dto.getTitulo()); // Define o título
        tarefa.setDescricao(dto.getDescricao()); // Define a descrição
        tarefa.setConcluida(dto.getConcluida()); // Define o status concluída
        tarefa.setPrazo(dto.getPrazo()); // Define o prazo
        return tarefa; // Retorna a entidade preenchida
    }

    public static List<TarefaDTO> toDTOList(List<Tarefa> tarefas) {
        // Metodo que converte uma lista de entidades para uma lista de DTOs usando Streams do Java
        return tarefas.stream()
                .map(Mapper::toDTO) // Para cada item da lista, chama o metodo toDTO
                .collect(Collectors.toList()); // Coleta os resultados em uma lista
    }

    // Usuario mapeado também porem não finalizado

    public static UsuarioDTO toDTO(Usuario usuario) {
        // Converte uma entidade Usuario para UsuarioDTO
        if (usuario == null) return null; // Retorna nulo se usuário nulo
        UsuarioDTO dto = new UsuarioDTO(); // Cria novo DTO
        dto.setId(usuario.getId()); // Copia id
        dto.setUsername(usuario.getUsername()); // Copia username
        dto.setRole(usuario.getRole()); // Copia papel do usuário
        return dto; // Retorna DTO preenchido
    }

    public static Usuario toEntity(UsuarioDTO dto) {
        // Converte DTO para entidade Usuario
        if (dto == null) return null; // Retorna nulo se dto nulo
        Usuario usuario = new Usuario(); // Cria nova entidade
        usuario.setId(dto.getId()); // Define id
        usuario.setUsername(dto.getUsername()); // Define username
        usuario.setRole(dto.getRole()); // Define papel
        return usuario; // Retorna entidade preenchida
    }
}
