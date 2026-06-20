package br.com.bibliotecadigital.service;

import br.com.bibliotecadigital.dto.*;
import br.com.bibliotecadigital.exception.*;
import br.com.bibliotecadigital.model.*;
import br.com.bibliotecadigital.repository.*;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CadastroService {
  private final AutorRepository autores;
  private final CategoriaRepository categorias;
  private final UsuarioRepository usuarios;

  public CadastroService(AutorRepository a, CategoriaRepository c, UsuarioRepository u) {
    autores = a;
    categorias = c;
    usuarios = u;
  }

  @Transactional
  public Autor autor(NomeRequest r) {
    String n = r.nome().trim();
    if (autores.existsByNomeIgnoreCase(n)) throw new RegraNegocioException("Autor já cadastrado");
    return autores.save(new Autor(n));
  }

  @Transactional
  public Categoria categoria(NomeRequest r) {
    String n = r.nome().trim();
    if (categorias.existsByNomeIgnoreCase(n))
      throw new RegraNegocioException("Categoria já cadastrada");
    return categorias.save(new Categoria(n));
  }

  @Transactional
  public Usuario usuario(UsuarioRequest r) {
    String e = r.email().trim().toLowerCase();
    if (usuarios.existsByEmailIgnoreCase(e)) throw new RegraNegocioException("Email já cadastrado");
    return usuarios.save(new Usuario(r.nome().trim(), e));
  }

  @Transactional(readOnly = true)
  public List<Autor> autores() {
    return autores.findAll(Sort.by("nome"));
  }

  @Transactional(readOnly = true)
  public List<Categoria> categorias() {
    return categorias.findAll(Sort.by("nome"));
  }

  @Transactional(readOnly = true)
  public List<Usuario> usuarios() {
    return usuarios.findAll(Sort.by("nome"));
  }
}
