package com.example.GerenciadorDeTarefas.dto;
// Define o pacote para esta classe DTO de usuário, também organizando o projeto.

public class UsuarioDTO {
// Declara a classe pública UsuarioDTO, usada para transferir dados do usuário entre camadas.

    private Long id;
    // Campo que armazena o identificador único do usuário.

    private String username;
    // Campo para armazenar o nome de usuário para login.

    private String role;
    // Campo que guarda o papel ou perfil do usuário (exemplo: ADMIN ou USER).

    // Métodos para acessar e modificar os campos privados.

    public Long getId() { return id; }
    // Metodo para obter o valor do id.

    public void setId(Long id) { this.id = id; }
    // Metodo para definir o valor do id.

    public String getUsername() { return username; }
    // Metodo para obter o nome de usuário.

    public void setUsername(String username) { this.username = username; }
    // Metodo para definir ou alterar o nome do usuário.

    public String getRole() { return role; }
    // Metodo para saber qual é o papel do usuário.

    public void setRole(String role) { this.role = role; }
    // Metodo para definir ou mudar o papel do usuário.
}
