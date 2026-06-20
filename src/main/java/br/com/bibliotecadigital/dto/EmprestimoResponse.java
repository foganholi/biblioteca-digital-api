package br.com.bibliotecadigital.dto;

import br.com.bibliotecadigital.model.StatusEmprestimo;
import java.time.LocalDate;

public record EmprestimoResponse(
    Long id,
    Long livroId,
    String livro,
    Long usuarioId,
    String usuario,
    LocalDate dataEmprestimo,
    LocalDate dataDevolucao,
    StatusEmprestimo status) {}
