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
class SaleControllerTest {

    @Autowired
    MockMvc mvc;

    @Test
    void criaECancelaVenda_ok() throws Exception {
        // cria
        var create = """
          {"number":"S-9999","clientCode":1003,"robotId":"R-104"}
        """;
        mvc.perform(post("/acmebots/cadastro/cadvenda")
                .contentType(MediaType.APPLICATION_JSON)
                .content(create))
            .andExpect(status().isOk())
            .andExpect(content().string("true"));

        // cancela
        var cancel = """
          {"numero":"S-9999"}
        """;
        mvc.perform(delete("/acmebots/cadastro/cancelavenda")
                .contentType(MediaType.APPLICATION_JSON)
                .content(cancel))
            .andExpect(status().isOk())
            .andExpect(content().string("true"));
    }
}
