package tp3.tp3projeto_de_bloco;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import tp3.tp3projeto_de_bloco.models.Conta;
import tp3.tp3projeto_de_bloco.repository.ContaRepository;
import tp3.tp3projeto_de_bloco.service.ContaService;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class ContaServiceTest {

    private ContaRepository contaRepository;
    private ContaService contaService;

    @BeforeEach
    void setUp() {
        contaRepository = Mockito.mock(ContaRepository.class);
        contaService = new ContaService(contaRepository);
    }

    @Test
    void deveConsultarTodasAsContas() {
        Conta conta1 = new Conta(1L, "Matheus", 100.0);
        Conta conta2 = new Conta(2L, "Ana", 200.0);
        when(contaRepository.findAll()).thenReturn(List.of(conta1, conta2));

        List<Conta> contas = contaService.consultarContasDb();

        assertThat(contas).hasSize(2);
        verify(contaRepository).findAll();
    }

    @Test
    void deveIncluirConta() {
        Conta contaSalva = new Conta(1L, "João", 500.0);
        when(contaRepository.save(any(Conta.class))).thenReturn(contaSalva);

        Conta resultado = contaService.incluirContaDb("João", 500.0);

        assertThat(resultado.getNome()).isEqualTo("João");
        assertThat(resultado.getSaldo()).isEqualTo(500.0);
        verify(contaRepository).save(any(Conta.class));
    }

    @Test
    void deveExcluirContaPorId() {
        long id = 1L;

        contaService.excluirContaDb(id);

        verify(contaRepository).deleteById(id);
    }

    @Test
    void deveConsultarContaPorId() {
        Conta conta = new Conta(1L, "Maria", 300.0);
        when(contaRepository.findById(1L)).thenReturn(Optional.of(conta));

        Optional<Conta> resultado = contaService.consultarContaDb(1L);

        assertThat(resultado).isPresent();
        assertThat(resultado.get().getNome()).isEqualTo("Maria");
    }

    @Test
    void deveAlterarSaldoDaConta() {
        Conta conta = new Conta(1L, "Pedro", 100.0);
        when(contaRepository.findById(1L)).thenReturn(Optional.of(conta));

        contaService.alterarSaldoDb(1L, 999.0);

        assertThat(conta.getSaldo()).isEqualTo(999.0);
        verify(contaRepository).save(conta);
    }
}
