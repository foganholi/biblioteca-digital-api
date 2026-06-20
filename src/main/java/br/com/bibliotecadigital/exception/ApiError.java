package br.com.bibliotecadigital.exception;

import java.time.LocalDateTime;
import java.util.Map;

public record ApiError(
    LocalDateTime timestamp, int status, String mensagem, Map<String, String> campos) {}
