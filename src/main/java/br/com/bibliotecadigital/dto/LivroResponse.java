package br.com.bibliotecadigital.dto;

public record LivroResponse(
    Long id,
    String titulo,
    Integer anoPublicacao,
    String isbn,
    boolean disponivel,
    Long autorId,
    String autor,
    Long categoriaId,
    String categoria) {}
