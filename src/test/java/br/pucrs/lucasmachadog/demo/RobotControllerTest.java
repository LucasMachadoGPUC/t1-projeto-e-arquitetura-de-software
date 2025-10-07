// test/RobotControllerTest.java
package br.pucrs.lucasmachadog.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RobotControllerTest {
  @Autowired MockMvc mvc;

  @Test
  void listarRobos_ok() throws Exception {
    mvc.perform(get("/acmebots/listarobos"))
      .andExpect(status().isOk())
      .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
  }

  @Test
  void validarMetric_ok() throws Exception {
    var body = """
      {"autonomia":150,"carga":20,"temperatura":60}
    """;
    mvc.perform(post("/acmebots/validarobometric")
        .contentType(MediaType.APPLICATION_JSON).content(body))
      .andExpect(status().isOk());
  }
}
