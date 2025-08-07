package com.LiterAlura.LiterAluraChallenge.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

// Ignora outras propriedades que a API possa retornar e que não nos interessam
@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosAutor(
        // @JsonAlias mapeia o nome do campo no JSON para o nosso atributo
        @JsonAlias("name") String nome,
        @JsonAlias("birth_year") Integer anoNascimento,
        @JsonAlias("death_year") Integer anoFalecimento
) {}