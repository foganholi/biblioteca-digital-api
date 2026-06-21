package br.com.bibliotecadigital.repository;

import br.com.bibliotecadigital.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface LivroRepository
    extends JpaRepository<Livro, Long>, JpaSpecificationExecutor<Livro> {
  boolean existsByIsbn(String isbn);
}
