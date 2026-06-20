package br.com.bibliotecadigital.service;

import br.com.bibliotecadigital.dto.*;
import br.com.bibliotecadigital.exception.*;
import br.com.bibliotecadigital.model.*;
import br.com.bibliotecadigital.repository.*;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmprestimoService {
  private final EmprestimoRepository emprestimos;
  private final LivroRepository livros;
  private final UsuarioRepository usuarios;

  public EmprestimoService(EmprestimoRepository e, LivroRepository l, UsuarioRepository u) {
    emprestimos = e;
    livros = l;
    usuarios = u;
  }

  @Transactional
  public EmprestimoResponse emprestar(EmprestimoRequest r) {
    Livro l =
        livros
            .findById(r.livroId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado"));
    if (!l.isDisponivel()) throw new RegraNegocioException("Livro indisponível para empréstimo");
    Usuario u =
        usuarios
            .findById(r.usuarioId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
    l.emprestar();
    return cv(emprestimos.save(new Emprestimo(l, u)));
  }

  @Transactional
  public EmprestimoResponse devolver(Long id) {
    Emprestimo e = entidade(id);
    if (e.getStatus() == StatusEmprestimo.DEVOLVIDO)
      throw new RegraNegocioException("Empréstimo já devolvido");
    e.devolver();
    e.getLivro().devolver();
    return cv(e);
  }

  @Transactional(readOnly = true)
  public List<EmprestimoResponse> ativos() {
    return emprestimos.findByStatusOrderByDataEmprestimoDesc(StatusEmprestimo.ATIVO).stream()
        .map(this::cv)
        .toList();
  }

  private Emprestimo entidade(Long id) {
    return emprestimos
        .findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Empréstimo não encontrado"));
  }

  private EmprestimoResponse cv(Emprestimo e) {
    return new EmprestimoResponse(
        e.getId(),
        e.getLivro().getId(),
        e.getLivro().getTitulo(),
        e.getUsuario().getId(),
        e.getUsuario().getNome(),
        e.getDataEmprestimo(),
        e.getDataDevolucao(),
        e.getStatus());
  }
}
