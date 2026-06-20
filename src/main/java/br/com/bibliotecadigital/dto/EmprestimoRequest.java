package br.com.bibliotecadigital.dto;

import jakarta.validation.constraints.*;

public record EmprestimoRequest(
    @NotNull @Positive Long livroId, @NotNull @Positive Long usuarioId) {}
