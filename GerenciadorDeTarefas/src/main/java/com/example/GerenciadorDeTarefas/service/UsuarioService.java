// Pacote onde a classe está localizada, organizando a estrutura do projeto
package com.example.GerenciadorDeTarefas.service;

// Importa a anotação @Service do Spring para registrar esta classe como um componente de serviço
import org.springframework.stereotype.Service;

// Importa a classe Usuario para ser manipulada por esta classe de serviço
import com.example.GerenciadorDeTarefas.model.Usuario;

// Importa o repositório UsuarioRepository para acessar os dados da entidade Usuario no banco
import com.example.GerenciadorDeTarefas.repository.UsuarioRepository;

// Importa a interface PasswordEncoder do Spring Security para criptografar senhas
import org.springframework.security.crypto.password.PasswordEncoder;

// Importa Optional para usar no metodo buscarPorUsername
import java.util.Optional;

/**
 * Classe de serviço responsável pela lógica de negócios relacionada a usuários.
 * Essa classe é um componente gerenciado pelo Spring (@Service),
 * responsável por interagir com o repositório e manipular dados de usuários.
 */
@Service // Indica que esta classe é um serviço, usado para separar a lógica da aplicação
public class UsuarioService {

    // Instância do repositório para realizar operações no banco de dados
    private final UsuarioRepository usuarioRepository;

    // Instância do codificador de senha (BCrypt), para garantir segurança na senha do usuário
    private final PasswordEncoder passwordEncoder;

    /**
     * Construtor da classe que utiliza injeção de dependência para os componentes necessários:
     * o repositório de usuário e o codificador de senha.
     *
     * @param usuarioRepository interface de acesso ao banco
     * @param passwordEncoder codificador de senhas para segurança
     */
    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Metodo para salvar um novo usuário no banco.
     * A senha recebida é criptografada antes de ser armazenada para segurança.
     *
     * @param username o nome do usuário para login
     * @param senha a senha fornecida pelo usuário (texto puro)
     * @param role o papel/perfil atribuído ao usuário (ex: ADMIN, USER)
     * @return o objeto usuario salvo e persistido no banco de dados
     */
    public Usuario salvarUsuario(String username, String senha, String role) {
        Usuario usuario = new Usuario(); // Cria nova instância da entidade Usuario
        usuario.setUsername(username); // Define o nome de usuário

        // Criptografa a senha usando BCrypt antes de guardar no banco de dados
        usuario.setPassword(passwordEncoder.encode(senha));

        // Define o papel (role) do usuário para controle de acesso e permissões
        usuario.setRole(role);

        // Salva o usuário no banco e retorna a entidade persistida
        return usuarioRepository.save(usuario);
    }

    /**
     * Metodo que busca um usuário pelo username, retornando um Optional.
     * Importante para evitar duplicidade durante inicialização.
     *
     * @param username nome de usuário para busca
     * @return Optional<Usuario> contendo usuário encontrado ou vazio se não existir
     */
    public Optional<Usuario> buscarPorUsername(String username) {
        // Usa o repositório para buscar o usuário no banco
        return usuarioRepository.findByUsername(username);
    }
}

