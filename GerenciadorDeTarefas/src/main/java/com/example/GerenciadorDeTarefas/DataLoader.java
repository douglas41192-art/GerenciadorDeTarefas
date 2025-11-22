// Define o pacote onde a classe estará conforme a estrutura do projeto
package com.example.GerenciadorDeTarefas;

// Importa a anotação @PostConstruct para executar o metodo automaticamente após iniciar o contexto Spring
import jakarta.annotation.PostConstruct;

// Importa anotação para registrar esta classe como componente gerenciado pelo Spring
import org.springframework.stereotype.Component;

// Importa o serviço de usuários para poder usar seu metodo de cadastro
import com.example.GerenciadorDeTarefas.service.UsuarioService;

/**
 * Classe responsável por carregar dados iniciais no banco para teste.
 * A anotação @Component faz com que o Spring a crie automaticamente no start da aplicação.
 */
@Component
public class DataLoader {

    // Serviço que oferece operações para criar e gerenciar usuários
    private final UsuarioService usuarioService;

    /**
     * Construtor que injeta o serviço de usuários via injeção de dependência do Spring.
     * @param usuarioService serviço para manipular usuários
     */
    public DataLoader(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * Metodo executado automaticamente logo após a criação do componente DataLoader.
     * Usado para popular o banco com usuários iniciais para testes.
     */
    @PostConstruct
    public void loadData() {
        // Verifica se o usuário 'admin' já existe no banco para evitar duplicatas
        if (usuarioService.buscarPorUsername("admin").isEmpty()) {
            // Se não existir, cria o usuário admin com a senha em texto,
            // a criptografia será feita dentro do salvarUsuario
            usuarioService.salvarUsuario("admin", "senhaSegura2025", "ADMIN");
        }
        // Verifica se o usuário 'user' já existe no banco para evitar duplicatas
        if (usuarioService.buscarPorUsername("user").isEmpty()) {
            // Se não existir, cria o usuário comum com senha em texto
            usuarioService.salvarUsuario("user", "senha123", "USER");
        }
    }
}

