package br.com.bibliotecadigital.controller;

import br.com.bibliotecadigital.dto.*;
import br.com.bibliotecadigital.service.EmprestimoService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {
  private final EmprestimoService s;

  public EmprestimoController(EmprestimoService s) {
    this.s = s;
  }

  @PostMapping
  public ResponseEntity<EmprestimoResponse> emprestar(@Valid @RequestBody EmprestimoRequest r) {
    EmprestimoResponse e = s.emprestar(r);
    return ResponseEntity.created(URI.create("/emprestimos/" + e.id())).body(e);
  }

  @PatchMapping("/{id}/devolucao")
  public EmprestimoResponse devolver(@PathVariable @Positive Long id) {
    return s.devolver(id);
  }

  @GetMapping("/ativos")
  public List<EmprestimoResponse> ativos() {
    return s.ativos();
  }
}
