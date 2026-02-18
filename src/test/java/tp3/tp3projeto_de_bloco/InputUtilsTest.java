package tp3.tp3projeto_de_bloco;

import org.junit.jupiter.api.Test;
import tp3.tp3projeto_de_bloco.utils.InputUtils;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import static org.assertj.core.api.Assertions.assertThat;

class InputUtilsTest {

    private InputUtils criarUtilsComEntrada(String entrada) {
        ByteArrayInputStream in = new ByteArrayInputStream(entrada.getBytes(StandardCharsets.UTF_8));
        return new InputUtils(in);
    }

    @Test
    void deveLerIntCorretamente() {
    InputUtils utils = criarUtilsComEntrada("42\n");
    int resultado = utils.lerInt();
    assertThat(resultado).isEqualTo(42);
}

    @Test
    void deveLerLongCorretamente() {
        InputUtils utils = criarUtilsComEntrada("123456789\n");
        long resultado = utils.lerLong();
        assertThat(resultado).isEqualTo(123456789L);
    }

    @Test
    void deveLerDoubleCorretamente() {
        InputUtils utils = criarUtilsComEntrada("3.14\n");
        double resultado = utils.lerDouble();
        assertThat(resultado).isEqualTo(3.14);
    }

    @Test
    void deveLerTextoNaoVazio() {
        InputUtils utils = criarUtilsComEntrada("Matheus\n");
        String texto = utils.lerTexto();
        assertThat(texto).isEqualTo("Matheus");
    }
}