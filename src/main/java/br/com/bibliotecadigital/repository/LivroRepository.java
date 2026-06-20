package br.com.bibliotecadigital.repository;

import br.com.bibliotecadigital.model.Livro;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {
  boolean existsByIsbn(String isbn);

  List<Livro> findByDisponivelOrderByTitulo(boolean disponivel);

  List<Livro> findByAutorIdOrderByTitulo(Long autorId);

  List<Livro> findByCategoriaIdOrderByTitulo(Long categoriaId);
}
