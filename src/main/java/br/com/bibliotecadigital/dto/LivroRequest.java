package br.com.bibliotecadigital.dto;

import jakarta.validation.constraints.*;

public record LivroRequest(
    @NotBlank @Size(max = 180) String titulo,
    @NotNull @Min(0) Integer anoPublicacao,
    @NotBlank @Size(max = 20) String isbn,
    @NotNull @Positive Long autorId,
    @NotNull @Positive Long categoriaId) {}
