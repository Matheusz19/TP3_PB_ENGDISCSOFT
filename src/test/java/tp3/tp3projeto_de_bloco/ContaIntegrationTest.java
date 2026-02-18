package tp3.tp3projeto_de_bloco;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import tp3.tp3projeto_de_bloco.repository.ContaRepository;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class ContaIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private ContaRepository contaRepository;

    @Test
    void deveCriarContaViaHttp() {

        restTemplate.postForEntity(
                "http://localhost:" + port + "/contas",
                null,
                String.class
        );

        assertThat(contaRepository.findAll()).isNotEmpty();
    }
}
