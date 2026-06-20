package br.com.bibliotecadigital.controller;

import br.com.bibliotecadigital.dto.*;
import br.com.bibliotecadigital.service.LivroService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/livros")
public class LivroController {
  private final LivroService s;

  public LivroController(LivroService s) {
    this.s = s;
  }

  @PostMapping
  public ResponseEntity<LivroResponse> criar(@Valid @RequestBody LivroRequest r) {
    LivroResponse l = s.criar(r);
    return ResponseEntity.created(URI.create("/livros/" + l.id())).body(l);
  }

  @GetMapping
  public List<LivroResponse> listar(
      @RequestParam(required = false) Boolean disponivel,
      @RequestParam(required = false) @Positive Long autorId,
      @RequestParam(required = false) @Positive Long categoriaId) {
    return s.listar(disponivel, autorId, categoriaId);
  }
}
