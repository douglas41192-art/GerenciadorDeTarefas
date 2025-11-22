package com.example.GerenciadorDeTarefas.service;

// Importa Collections para criar um conjunto imutável de permissões (roles)
import java.util.Collections;

// Importa a classe User do Spring Security, que é uma implementação padrão de UserDetails
import org.springframework.security.core.userdetails.User;

// Interface Spring Security que representa detalhes do usuário para autenticação
import org.springframework.security.core.userdetails.UserDetails;

// Interface do Spring Security que provê metodo para buscar usuário pelo username
import org.springframework.security.core.userdetails.UserDetailsService;

// Exceção lançada quando usuário não é encontrado na base
import org.springframework.security.core.userdetails.UsernameNotFoundException;

// Define que esta classe é um componente de serviço gerenciado pelo Spring
import org.springframework.stereotype.Service;

// Importa a entidade Usuario que representa o usuário na camada de dados
import com.example.GerenciadorDeTarefas.model.Usuario;

// Importa repositório para acessar os dados de usuário no banco
import com.example.GerenciadorDeTarefas.repository.UsuarioRepository;

/**
 * Implementação da interface UserDetailsService do Spring Security.
 * Esta classe é responsável por buscar os detalhes do usuário na base de dados
 * para que o Spring Security execute a autenticação e autorização.
 */
@Service // Registra essa classe como serviço de negócio no Spring
public class UsuarioDetailsService implements UserDetailsService {

    // Repositório para acesso à entidade Usuario
    private final UsuarioRepository usuarioRepository;

    // Injeção de dependência via construtor para garantir repositório disponível
    public UsuarioDetailsService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    /**
     * Sobrescreve metodo para carregar usuário pelo username.
     * Esse metodo é usado pelo Spring Security para carregar dados do usuário durante a autenticação.
     *
     * @param username nome de usuário para busca
     * @return UserDetails objeto com informações do usuário (nome, senha, roles)
     * @throws UsernameNotFoundException se usuário não existir na base
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Busca usuário no banco pelo username usando metodo do repositório
        Usuario usuario = usuarioRepository.findByUsername(username)
                // Se usuário não for encontrado, lança exceção para o Spring saber
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado"));

        // Cria e retorna objeto UserDetails padrão do Spring com dados do usuário
        // Aqui definimos o usuário, a senha já codificada e a autoridade/role
        return new User(
                usuario.getUsername(),                  // Nome do usuário
                usuario.getPassword(),                  // Senha (criptografada)
                Collections.singleton(() -> "ROLE_" + usuario.getRole()) // Função do usuário com prefixo ROLE_
        );
    }
}
