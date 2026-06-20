package br.com.bibliotecadigital.dto;

import jakarta.validation.constraints.*;

public record NomeRequest(@NotBlank @Size(max = 140) String nome) {}
