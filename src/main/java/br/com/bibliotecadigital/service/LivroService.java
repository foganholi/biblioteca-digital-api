package br.com.bibliotecadigital.service;

import br.com.bibliotecadigital.dto.LivroRequest;
import br.com.bibliotecadigital.dto.LivroResponse;
import br.com.bibliotecadigital.exception.RecursoNaoEncontradoException;
import br.com.bibliotecadigital.exception.RegraNegocioException;
import br.com.bibliotecadigital.model.Autor;
import br.com.bibliotecadigital.model.Categoria;
import br.com.bibliotecadigital.model.Livro;
import br.com.bibliotecadigital.repository.AutorRepository;
import br.com.bibliotecadigital.repository.CategoriaRepository;
import br.com.bibliotecadigital.repository.LivroRepository;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LivroService {
  private final LivroRepository livros;
  private final AutorRepository autores;
  private final CategoriaRepository categorias;

  public LivroService(LivroRepository l, AutorRepository a, CategoriaRepository c) {
    livros = l;
    autores = a;
    categorias = c;
  }

  @Transactional
  public LivroResponse criar(LivroRequest request) {
    String isbn = request.isbn().trim();
    if (livros.existsByIsbn(isbn)) throw new RegraNegocioException("ISBN já cadastrado");
    Autor autor =
        autores
            .findById(request.autorId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado"));
    Categoria categoria =
        categorias
            .findById(request.categoriaId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));
    return converter(
        livros.save(
            new Livro(request.titulo().trim(), request.anoPublicacao(), isbn, autor, categoria)));
  }

  @Transactional(readOnly = true)
  public List<LivroResponse> listar(Boolean disponivel, Long autorId, Long categoriaId) {
    Specification<Livro> specification =
        (root, query, builder) -> {
          List<Predicate> filtros = new ArrayList<>();
          if (disponivel != null) filtros.add(builder.equal(root.get("disponivel"), disponivel));
          if (autorId != null) filtros.add(builder.equal(root.get("autor").get("id"), autorId));
          if (categoriaId != null)
            filtros.add(builder.equal(root.get("categoria").get("id"), categoriaId));
          query.orderBy(builder.asc(root.get("titulo")));
          return builder.and(filtros.toArray(Predicate[]::new));
        };
    return livros.findAll(specification).stream().map(this::converter).toList();
  }

  private LivroResponse converter(Livro livro) {
    return new LivroResponse(
        livro.getId(),
        livro.getTitulo(),
        livro.getAnoPublicacao(),
        livro.getIsbn(),
        livro.isDisponivel(),
        livro.getAutor().getId(),
        livro.getAutor().getNome(),
        livro.getCategoria().getId(),
        livro.getCategoria().getNome());
  }
}
