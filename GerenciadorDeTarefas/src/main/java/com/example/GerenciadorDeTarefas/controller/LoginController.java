// Define o pacote do controller, ajuste para o caminho do seu projeto
package com.example.GerenciadorDeTarefas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller responsável por servir a página de login customizada.
 */
@Controller // Indica que é um controller MVC que retorna views (HTML)
public class LoginController {

    /**
     * Metodo que responde ao GET /login para mostrar a página de login.
     * @return nome do template de login (login.html).
     */
    @GetMapping("/login")
    public String login() {
        // Retorna o nome do arquivo template no diretório resources/templates
        return "login";
    }
}


