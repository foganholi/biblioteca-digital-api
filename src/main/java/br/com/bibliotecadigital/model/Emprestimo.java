package br.com.bibliotecadigital.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Emprestimo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "livro_id")
  private Livro livro;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "usuario_id")
  private Usuario usuario;

  @Column(nullable = false)
  private LocalDate dataEmprestimo;

  private LocalDate dataDevolucao;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 20)
  private StatusEmprestimo status;

  protected Emprestimo() {}

  public Emprestimo(Livro livro, Usuario usuario) {
    this.livro = livro;
    this.usuario = usuario;
    this.dataEmprestimo = LocalDate.now();
    this.status = StatusEmprestimo.ATIVO;
  }

  public void devolver() {
    dataDevolucao = LocalDate.now();
    status = StatusEmprestimo.DEVOLVIDO;
  }

  public Long getId() {
    return id;
  }

  public Livro getLivro() {
    return livro;
  }

  public Usuario getUsuario() {
    return usuario;
  }

  public LocalDate getDataEmprestimo() {
    return dataEmprestimo;
  }

  public LocalDate getDataDevolucao() {
    return dataDevolucao;
  }

  public StatusEmprestimo getStatus() {
    return status;
  }
}
