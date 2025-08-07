package com.LiterAlura.LiterAluraChallenge.repository;

import com.LiterAlura.LiterAluraChallenge.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    Optional<Autor> findByNomeContainingIgnoreCase(String nomeAutor);

    // Consulta derivada pelo nome do método para buscar autores vivos em um determinado ano.
    // O Spring entende que deve buscar onde o ano de nascimento é menor ou igual ao ano fornecido
    // E onde o ano de falecimento é maior ou igual ao ano fornecido.
    List<Autor> findByAnoNascimentoLessThanEqualAndAnoFalecimentoGreaterThanEqual(int ano, int ano2);
}