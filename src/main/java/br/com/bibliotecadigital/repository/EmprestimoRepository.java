package br.com.bibliotecadigital.repository;

import br.com.bibliotecadigital.model.*;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
  List<Emprestimo> findByStatusOrderByDataEmprestimoDesc(StatusEmprestimo status);
}
