package com.LiterAlura.LiterAluraChallenge.repository;

import com.LiterAlura.LiterAluraChallenge.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    List<Livro> findByIdioma(String idioma);

    // Nova consulta derivada para contar livros por idioma.
    long countByIdioma(String idioma);
}