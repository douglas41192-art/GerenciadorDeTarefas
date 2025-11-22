package com.example.GerenciadorDeTarefas.repository;

// Importa a classe Optional para representar um possível valor nulo ao buscar por usuário
import java.util.Optional;

// Importa a interface JpaRepository que traz métodos prontos para operações de banco de dados
import org.springframework.data.jpa.repository.JpaRepository;

// Importa a anotação para registrar o componente do Spring como repositório
import org.springframework.stereotype.Repository;

// Importa a classe de entidade Usuario que será representada pelo repositório
import com.example.GerenciadorDeTarefas.model.Usuario;

/**
 * Interface que será usada para acessar e manipular os dados da entidade Usuario no banco
 * Ela herda métodos prontos da JpaRepository para operações básicas (salvar, buscar, deletar)
 * A JpaRepository recebe dois parâmetros genéricos:
 * - O tipo da entidade: Usuario
 * - O tipo da chave primária da entidade: Long
 */
@Repository // Registra essa interface no Spring para ser injetada e usada como repositório
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    /**
     * Metodo customizado para buscar um usuário pelo username (login)
     * O Spring Data JPA interpreta o nome desse metodo e gera a busca automaticamente
     *
     * @param username nome do usuário para busca
     * @return Optional contendo o usuário encontrado ou vazio se não encontrar
     */
    Optional<Usuario> findByUsername(String username);
}

