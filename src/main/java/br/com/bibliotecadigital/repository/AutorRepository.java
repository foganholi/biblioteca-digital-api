package br.com.bibliotecadigital.repository;

import br.com.bibliotecadigital.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor, Long> {
  boolean existsByNomeIgnoreCase(String nome);
}
