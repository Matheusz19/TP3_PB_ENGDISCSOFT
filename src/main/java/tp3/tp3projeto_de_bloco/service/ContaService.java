package tp3.tp3projeto_de_bloco.service;

import org.springframework.stereotype.Service;
import tp3.tp3projeto_de_bloco.models.Conta;
import tp3.tp3projeto_de_bloco.repository.ContaRepository;
import java.util.*;

@Service
public class ContaService {
    private final ContaRepository contaRepository;

    public ContaService(ContaRepository contaRepository) {
        this.contaRepository = contaRepository;
    }

    public List<Conta> consultarContasDb() {
        return contaRepository.findAll();
    }

    public Conta incluirContaDb(String nome, double saldo) {
        Conta conta = new Conta(0, nome, saldo);
        contaRepository.save(conta);
        return conta;
    }

    public void excluirContaDb(long id) {
        contaRepository.deleteById(id);
    }

    public Optional<Conta> consultarContaDb(long id) {
        return contaRepository.findById(id);
    }

    public void alterarSaldoDb(long id, double Saldo) {
        try {
            Conta conta =  contaRepository.findById(id).get();
            conta.setSaldo(Saldo);
            contaRepository.save(conta);
        }
        catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
