package br.com.bibliotecadigital;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class BibliotecaDigitalApplicationTests {
  @Autowired MockMvc mvc;

  @Test
  void deveImpedirEmprestimoDeLivroIndisponivel() throws Exception {
    mvc.perform(
            post("/emprestimos")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"livroId\":2,\"usuarioId\":2}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.mensagem").value("Livro indisponível para empréstimo"));
  }
}
