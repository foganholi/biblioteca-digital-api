package br.com.bibliotecadigital.service;

import br.com.bibliotecadigital.dto.EmprestimoRequest;
import br.com.bibliotecadigital.dto.EmprestimoResponse;
import br.com.bibliotecadigital.exception.RecursoNaoEncontradoException;
import br.com.bibliotecadigital.exception.RegraNegocioException;
import br.com.bibliotecadigital.model.Emprestimo;
import br.com.bibliotecadigital.model.Livro;
import br.com.bibliotecadigital.model.StatusEmprestimo;
import br.com.bibliotecadigital.model.Usuario;
import br.com.bibliotecadigital.repository.EmprestimoRepository;
import br.com.bibliotecadigital.repository.LivroRepository;
import br.com.bibliotecadigital.repository.UsuarioRepository;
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
  public EmprestimoResponse emprestar(EmprestimoRequest request) {
    Livro livro =
        livros
            .findById(request.livroId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado"));
    if (!livro.isDisponivel())
      throw new RegraNegocioException("Livro indisponível para empréstimo");
    Usuario usuario =
        usuarios
            .findById(request.usuarioId())
            .orElseThrow(() -> new RecursoNaoEncontradoException("Usuário não encontrado"));
    livro.emprestar();
    return converter(emprestimos.save(new Emprestimo(livro, usuario)));
  }

  @Transactional
  public EmprestimoResponse devolver(Long id) {
    Emprestimo emprestimo = buscarEmprestimo(id);
    if (emprestimo.getStatus() == StatusEmprestimo.DEVOLVIDO)
      throw new RegraNegocioException("Empréstimo já devolvido");
    emprestimo.devolver();
    emprestimo.getLivro().devolver();
    return converter(emprestimo);
  }

  @Transactional(readOnly = true)
  public List<EmprestimoResponse> ativos() {
    return emprestimos.findByStatusOrderByDataEmprestimoDesc(StatusEmprestimo.ATIVO).stream()
        .map(this::converter)
        .toList();
  }

  private Emprestimo buscarEmprestimo(Long id) {
    return emprestimos
        .findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Empréstimo não encontrado"));
  }

  private EmprestimoResponse converter(Emprestimo emprestimo) {
    return new EmprestimoResponse(
        emprestimo.getId(),
        emprestimo.getLivro().getId(),
        emprestimo.getLivro().getTitulo(),
        emprestimo.getUsuario().getId(),
        emprestimo.getUsuario().getNome(),
        emprestimo.getDataEmprestimo(),
        emprestimo.getDataDevolucao(),
        emprestimo.getStatus());
  }
}
