package com.example.GerenciadorDeTarefas.config;

// Importa a anotação que indica para o Spring que essa classe é uma configuração
import org.springframework.context.annotation.Configuration;

// Importa anotação para habilitar a configuração de segurança web no Spring Security
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

// Importa configurador para desabilitar proteção CSRF de forma prática
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;

// Importa filtro de segurança para configurar regras de proteção nas requisições HTTP
import org.springframework.security.web.SecurityFilterChain;

// Importa anotação para expor métodos que criam beans gerenciados pelo Spring
import org.springframework.context.annotation.Bean;

// Importa objeto para configurar regras de autorização, autenticação e proteção via HTTP
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

// Importa codificador de senha para proteger senhas em hash
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

// Importa enum para gerenciar política de criação de sessão (stateful/stateless)
import org.springframework.security.config.http.SessionCreationPolicy;

// Importa manager responsável por orquestrar processo de autenticação
import org.springframework.security.authentication.AuthenticationManager;

// Importa builder para facilitar configuração do AuthenticationManager
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;

// Importa interface que busca informações do usuário para autenticação
import org.springframework.security.core.userdetails.UserDetailsService;

// Importa a classe ModelMapper para mapeamento automático entre objetos
import org.modelmapper.ModelMapper;

/**
 * Esta é a classe principal que configura toda a segurança da aplicação.
 * Ela define como as requisições HTTP serão protegidas, como as senhas serão codificadas,
 * e qual serviço será usado para carregar os detalhes do usuário na autenticação.
 * Além disso, expõe um bean do ModelMapper para ser utilizado amplamente no projeto,
 * com o objetivo de facilitar conversões entre DTOs e entidades.
 */
@Configuration // Marca essa classe como um arquivo de configuração Spring
@EnableWebSecurity // Ativa os recursos da segurança web do Spring Security
public class SecurityConfig {

    // Instância do serviço que carrega os dados do usuário para autenticação
    private final UserDetailsService usuarioDetailsService;

    // Injeção de dependência via construtor para vincular o serviço ao config
    public SecurityConfig(UserDetailsService usuarioDetailsService) {
        this.usuarioDetailsService = usuarioDetailsService;
    }

    /**
     * Metodo que cria o filtro de segurança da aplicação.
     * Define as regras para proteger as rotas e o tipo de autenticação permitida.
     *
     * @param http objeto HttpSecurity para configurar segurança das requisições HTTP
     * @return SecurityFilterChain configurado com as regras aplicadas
     * @throws Exception em caso de falha na configuração
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Desabilita a proteção CSRF pois estamos usando API REST sem sessão
                .csrf(AbstractHttpConfigurer::disable)
                // Define autorização das rotas: libera públicas, exige login nas demais
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/public/**",
                                "/swagger-ui/**",
                                "/v3/api-docs/**",
                                "/login",
                                "/css/**",
                                "/js/**",
                                "/images/**"
                        ) // liberação para login, Swagger, arquivos estáticos
                        .permitAll()
                        .anyRequest().authenticated() // exige autenticação nas demais rotas
                )
                // Configura a aplicação para uso de sessão quando requerida (stateful)
                .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED))
                // Configura autenticação via formulário HTML customizado
                .formLogin(form -> form
                        .loginPage("/login") // URL da sua página de login customizada
                        .permitAll() // permite acesso à página de login sem autenticação
                )
                // Configura logout com sucesso redirecionando para a página de login
                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout") // redireciona após logout
                        .permitAll() // permite realizar logout sem autenticação
                );
        return http.build();
    }

    /**
     * Define o codificador de senhas para o Spring usar para autenticação.
     * BCrypt é um metodo de hashing seguro para senhas.
     *
     * @return PasswordEncoder que usa BCrypt para hashing
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Cria um bean do tipo AuthenticationManager que será usado pelo Spring Security para autenticar usuários.
     *
     * @param http objeto HttpSecurity usado para configurar a segurança das requisições HTTP.
     * @return AuthenticationManager gerenciado pelo Spring que realiza a autenticação.
     * @throws Exception caso ocorra erro na configuração.
     */
    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        // Recupera o builder padrão para configurar o AuthenticationManager a partir do HttpSecurity
        AuthenticationManagerBuilder authBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);

        // Configura o builder para usar o serviço de usuários personalizado que carrega os dados do usuário do banco
        authBuilder.userDetailsService(usuarioDetailsService)
                // Configura o codificador de senha para comparar a senha digitada com o hash armazenado
                .passwordEncoder(passwordEncoder());

        // Constrói e retorna a instância do AuthenticationManager com as configurações aplicadas
        return authBuilder.build();
    }

    /**
     * Bean para o ModelMapper.
     * Este bean será injetado em classes de serviço para facilitar a conversão
     * automática entre entidades e DTOs, reduzindo código manual de mapeamento.
     *
     * @return nova instância de ModelMapper
     */
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
