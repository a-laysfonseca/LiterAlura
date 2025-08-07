package com.LiterAlura.LiterAluraChallenge.model;

import jakarta.persistence.*;

@Entity
@Table(name = "livros")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    private String idioma;
    private Integer totalDownloads;

    // Muitos livros podem pertencer a um autor.
    @ManyToOne
    private Autor autor;

    // Construtor padrão
    public Livro() {}

    // Getters e Setters
    // (Use o atalho da sua IDE para gerar)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Integer getTotalDownloads() {
        return totalDownloads;
    }

    public void setTotalDownloads(Integer totalDownloads) {
        this.totalDownloads = totalDownloads;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        String nomeAutor = (autor != null) ? autor.getNome() : "Autor desconhecido";
        return "----- LIVRO -----\n" +
                " Título: " + titulo + "\n" +
                " Autor: " + nomeAutor + "\n" +
                " Idioma: " + idioma + "\n" +
                " Número de downloads: " + totalDownloads + "\n" +
                "-----------------\n";
    }
}