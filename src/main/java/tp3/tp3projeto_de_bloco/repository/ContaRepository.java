package tp3.tp3projeto_de_bloco.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tp3.tp3projeto_de_bloco.models.Conta;

public interface ContaRepository extends JpaRepository<Conta, Long> {
}
