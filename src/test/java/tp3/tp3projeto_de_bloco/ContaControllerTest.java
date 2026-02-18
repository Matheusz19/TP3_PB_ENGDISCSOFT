package tp3.tp3projeto_de_bloco;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import tp3.tp3projeto_de_bloco.controller.ContaController;
import tp3.tp3projeto_de_bloco.models.Conta;
import tp3.tp3projeto_de_bloco.service.ContaService;

import java.util.List;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ContaController.class)
class ContaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ContaService contaService;

    @Test
    void deveListarContas() throws Exception {
        when(contaService.consultarContasDb())
                .thenReturn(List.of(new Conta(1L, "Matheus", 100.0)));

        mockMvc.perform(get("/contas"))
                .andExpect(status().isOk())
                .andExpect(view().name("contas"));
    }

    @Test
    void deveCriarConta() throws Exception {

        mockMvc.perform(post("/contas")
                        .param("nome", "NovaConta")
                        .param("saldo", "500"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/contas"));

        verify(contaService).incluirContaDb("NovaConta", 500.0);
    }

    @Test
    void deveExcluirConta() throws Exception {

        mockMvc.perform(post("/contas/excluir/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/contas"));

        verify(contaService).excluirContaDb(1L);
    }

    @Test
    void deveAlterarSaldo() throws Exception {

        mockMvc.perform(post("/contas/alterar/1")
                        .param("saldo", "999"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/contas"));

        verify(contaService).alterarSaldoDb(1L, 999.0);
    }
}
