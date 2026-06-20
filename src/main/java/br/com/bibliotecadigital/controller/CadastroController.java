package br.com.bibliotecadigital.controller;

import br.com.bibliotecadigital.dto.*;
import br.com.bibliotecadigital.model.*;
import br.com.bibliotecadigital.service.CadastroService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class CadastroController {
  private final CadastroService s;

  public CadastroController(CadastroService s) {
    this.s = s;
  }

  @PostMapping("/autores")
  public ResponseEntity<Autor> autor(@Valid @RequestBody NomeRequest r) {
    Autor x = s.autor(r);
    return ResponseEntity.created(URI.create("/autores/" + x.getId())).body(x);
  }

  @GetMapping("/autores")
  public List<Autor> autores() {
    return s.autores();
  }

  @PostMapping("/categorias")
  public ResponseEntity<Categoria> categoria(@Valid @RequestBody NomeRequest r) {
    Categoria x = s.categoria(r);
    return ResponseEntity.created(URI.create("/categorias/" + x.getId())).body(x);
  }

  @GetMapping("/categorias")
  public List<Categoria> categorias() {
    return s.categorias();
  }

  @PostMapping("/usuarios")
  public ResponseEntity<Usuario> usuario(@Valid @RequestBody UsuarioRequest r) {
    Usuario x = s.usuario(r);
    return ResponseEntity.created(URI.create("/usuarios/" + x.getId())).body(x);
  }

  @GetMapping("/usuarios")
  public List<Usuario> usuarios() {
    return s.usuarios();
  }
}
