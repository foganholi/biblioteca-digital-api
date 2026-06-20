package br.com.bibliotecadigital.repository;

import br.com.bibliotecadigital.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
  boolean existsByNomeIgnoreCase(String nome);
}
