package com.example.GerenciadorDeTarefas.model;

// Marca esta classe como uma entidade que será mapeada para uma tabela no banco de dados.
import jakarta.persistence.Entity;

// Indica qual atributo é a chave primária da tabela
import jakarta.persistence.Id;

// Para definir atributos específicos da coluna, como restrição de unicidade
import jakarta.persistence.Column;

// Para indicar que o valor do campo é gerado automaticamente
import jakarta.persistence.GeneratedValue;

// Estratégia para geração do valor da chave primária (auto incremento no banco)
import jakarta.persistence.GenerationType;


/**
 * Classe que representa a entidade Usuario no banco de dados.
 * Cada instância dessa classe corresponde a uma linha/tabela no banco.
 */
@Entity // Marca a classe para ser gerenciada como tabela no banco pelo JPA/Hibernate
public class Usuario {

    /**
     * Identificador único da entidade (chave primária)
     */
    @Id // Define campo id como chave primária da tabela
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Configura auto incremento no banco para id
    private Long id;

    /**
     * Nome de usuário do sistema, que deve ser único para evitar duplicidade
     */
    @Column(unique = true) // Garante que não existam dois usuários com mesmos nomes no banco
    private String    username;

    /**
     * Senha de acesso do usuário, armazenada sempre na forma criptografada (hash)
     * Nunca armazene ou manipule senhas em texto puro por segurança
     */
    private String password;

    /**
     * Papel ou perfil do usuário, que pode ser utilizado pelo Spring Security
     * para definir permissões (exemplos: "ADMIN", "USER")
     */
    private String role;

    // GETTERS E SETTERS

    /**
     * Retorna o ID do usuário
     * @return id
     */
    public Long getId() {
        return id;
    }

    /**
     * Define o ID do usuário
     * @param id identificaçao única do usuário
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * Retorna o nome de usuário (login)
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * Define o nome de usuário
     * @param username nome para login
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Retorna a senha do usuário (criptografada)
     * @return password senha protegida
     */
    public String getPassword() {
        return password;
    }

    /**
     * Define a senha do usuário (deve ser criptografada antes de chamar este metodo)
     * @param password senha criptografada
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Retorna o papel do usuário para autorização no sistema
     * @return role papel ou perfil do usuário
     */
    public String getRole() {
        return role;
    }

    /**
     * Define o papel do usuário
     * @param role papel/permisoes do usuário (ADMIN, USER)
     */
    public void setRole(String role) {
        this.role = role;
    }
}

