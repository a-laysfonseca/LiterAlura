package com.LiterAlura.LiterAluraChallenge.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity // Marca esta classe como uma entidade JPA (será uma tabela no banco)
@Table(name = "autores") // Define o nome da tabela no banco de dados
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Chave primária autoincrementável
    private Long id;

    @Column(unique = true) // O nome do autor deve ser único no banco
    private String nome;

    private Integer anoNascimento;
    private Integer anoFalecimento;

    // Um autor pode ter muitos livros. O 'mappedBy' indica que o relacionamento é gerenciado pela classe Livro (no campo 'autor')
    // A remoção de um autor removerá seus livros (CascadeType.ALL)
    // Os livros de um autor serão carregados junto com o autor (FetchType.EAGER)
    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Livro> livros = new ArrayList<>();

    // Construtor padrão (obrigatório para JPA)
    public Autor() {}

    // Getters e Setters
    // (Você pode gerar automaticamente na sua IDE. No IntelliJ, use Alt + Insert)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(Integer anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public Integer getAnoFalecimento() {
        return anoFalecimento;
    }

    public void setAnoFalecimento(Integer anoFalecimento) {
        this.anoFalecimento = anoFalecimento;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public void setLivros(List<Livro> livros) {
        livros.forEach(l -> l.setAutor(this)); // Garante a consistência do relacionamento
        this.livros = livros;
    }

    @Override
    public String toString() {
        // Pega apenas os títulos dos livros para evitar um loop infinito no toString
        List<String> titulosLivros = livros.stream().map(Livro::getTitulo).toList();
        return "Autor: " + nome + "\n" +
                " Ano de Nascimento: " + anoNascimento + "\n" +
                " Ano de Falecimento: " + anoFalecimento + "\n" +
                " Livros: " + titulosLivros;
    }
}