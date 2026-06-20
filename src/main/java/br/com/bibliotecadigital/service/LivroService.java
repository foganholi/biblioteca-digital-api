package br.com.bibliotecadigital.service;

import br.com.bibliotecadigital.dto.*;
import br.com.bibliotecadigital.exception.*;
import br.com.bibliotecadigital.model.*;
import br.com.bibliotecadigital.repository.*;
import java.util.List;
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
  public LivroResponse criar(LivroRequest r) {
    String isbn = r.isbn().trim();
    if (livros.existsByIsbn(isbn)) throw new RegraNegocioException("ISBN já cadastrado");
    Autor a =
        autores
            .findById(r.autorId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado"));
    Categoria c =
        categorias
            .findById(r.categoriaId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Categoria não encontrada"));
    return cv(livros.save(new Livro(r.titulo().trim(), r.anoPublicacao(), isbn, a, c)));
  }

  @Transactional(readOnly = true)
  public List<LivroResponse> listar(Boolean disponivel, Long autorId, Long categoriaId) {
    List<Livro> r;
    if (autorId != null) r = livros.findByAutorIdOrderByTitulo(autorId);
    else if (categoriaId != null) r = livros.findByCategoriaIdOrderByTitulo(categoriaId);
    else if (disponivel != null) r = livros.findByDisponivelOrderByTitulo(disponivel);
    else r = livros.findAll();
    return r.stream().map(this::cv).toList();
  }

  private LivroResponse cv(Livro l) {
    return new LivroResponse(
        l.getId(),
        l.getTitulo(),
        l.getAnoPublicacao(),
        l.getIsbn(),
        l.isDisponivel(),
        l.getAutor().getId(),
        l.getAutor().getNome(),
        l.getCategoria().getId(),
        l.getCategoria().getNome());
  }
}
