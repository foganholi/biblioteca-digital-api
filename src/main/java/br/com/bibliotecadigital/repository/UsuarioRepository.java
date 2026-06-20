package br.com.bibliotecadigital.repository;

import br.com.bibliotecadigital.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
  boolean existsByEmailIgnoreCase(String email);
}
