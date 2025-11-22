package com.example.GerenciadorDeTarefas.model;

// Importa a anotação JPA para mapear a classe como entidade do banco de dados
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// Importa a anotação Jackson para controlar a serialização JSON
import com.fasterxml.jackson.annotation.JsonProperty;

// Importa para manipular datas e horas modernas
import java.time.LocalDateTime;

// Indica que essa classe é uma entidade JPA, vinculada a uma tabela do banco
@Entity
// Define o nome da tabela no banco que armazenará os dados dessa entidade
@Table(name = "tarefas")
public class Tarefa {

    // Marca o atributo como chave primária da tabela
    @Id
    // Define que o valor do id será gerado automaticamente (auto-incremento)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Indica que o campo será somente de leitura no JSON (não aparecerá no corpo do POST/PUT)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;  // Identificador único da tarefa

    private String titulo;  // Campo que armazena o título da tarefa

    private String descricao; // Campo que armazena a descrição da tarefa

    private Boolean concluida; // Indica se a tarefa foi concluída

    private LocalDateTime prazo;  // Armazena a data e hora limite para conclusão da tarefa

    // Getter que retorna o id da tarefa
    public Long getId() {
        return id;
    }

    // Setter para definir o id da tarefa
    public void setId(Long id) {
        this.id = id;
    }

    // Getter para retornar o título da tarefa
    public String getTitulo() {
        return titulo;
    }

    // Setter para alterar o título da tarefa
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Getter para retornar a descrição da tarefa
    public String getDescricao() {
        return descricao;
    }

    // Setter para alterar a descrição da tarefa
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    // Getter para saber se a tarefa foi concluída
    public Boolean getConcluida() {
        return concluida;
    }

    // Setter para definir a tarefa como concluída ou não
    public void setConcluida(Boolean concluida) {
        this.concluida = concluida;
    }

    // Getter para acessar o prazo da tarefa
    public LocalDateTime getPrazo() {
        return prazo;
    }

    // Setter para definir ou alterar o prazo da tarefa
    public void setPrazo(LocalDateTime prazo) {
        this.prazo = prazo;
    }
}
