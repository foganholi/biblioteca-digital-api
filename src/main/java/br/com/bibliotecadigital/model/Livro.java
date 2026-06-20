package br.com.bibliotecadigital.model;

import jakarta.persistence.*;

@Entity
public class Livro {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 180)
  private String titulo;

  @Column(nullable = false)
  private Integer anoPublicacao;

  @Column(nullable = false, unique = true, length = 20)
  private String isbn;

  @Column(nullable = false)
  private boolean disponivel;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "autor_id")
  private Autor autor;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "categoria_id")
  private Categoria categoria;

  protected Livro() {}

  public Livro(
      String titulo, Integer anoPublicacao, String isbn, Autor autor, Categoria categoria) {
    this.titulo = titulo;
    this.anoPublicacao = anoPublicacao;
    this.isbn = isbn;
    this.autor = autor;
    this.categoria = categoria;
    this.disponivel = true;
  }

  public void emprestar() {
    disponivel = false;
  }

  public void devolver() {
    disponivel = true;
  }

  public Long getId() {
    return id;
  }

  public String getTitulo() {
    return titulo;
  }

  public Integer getAnoPublicacao() {
    return anoPublicacao;
  }

  public String getIsbn() {
    return isbn;
  }

  public boolean isDisponivel() {
    return disponivel;
  }

  public Autor getAutor() {
    return autor;
  }

  public Categoria getCategoria() {
    return categoria;
  }
}
