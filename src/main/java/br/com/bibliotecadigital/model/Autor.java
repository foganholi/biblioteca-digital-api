package br.com.bibliotecadigital.model;

import jakarta.persistence.*;

@Entity
public class Autor {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 140)
  private String nome;

  protected Autor() {}

  public Autor(String nome) {
    this.nome = nome;
  }

  public Long getId() {
    return id;
  }

  public String getNome() {
    return nome;
  }
}
