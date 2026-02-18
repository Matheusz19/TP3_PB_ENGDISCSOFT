package tp3.tp3projeto_de_bloco.cli;

import tp3.tp3projeto_de_bloco.models.Conta;
import tp3.tp3projeto_de_bloco.service.ContaService;
import tp3.tp3projeto_de_bloco.utils.InputUtils;

public class MenuConta {
    private final ContaService contaService;
    private final Conta conta;
    private final InputUtils inputUtils;

    public MenuConta(ContaService contaService, Conta conta) {
        this.contaService = contaService;
        this.conta = conta;
        this.inputUtils = new InputUtils(System.in);
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n--- Conta ID: " + conta.getId() + " ---");
            System.out.println(conta);
            System.out.println("1. Alterar saldo");
            System.out.println("2. Excluir conta");
            System.out.println("0. Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");

            opcao = inputUtils.lerInt();

            switch (opcao) {
                case 1 -> alterarSaldo();
                case 2 -> {
                    contaService.excluirContaDb(conta.getId());
                    System.out.println("Conta excluída com sucesso!");
                    return;
                }
                case 0 -> System.out.println("Voltando ao menu principal...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private void alterarSaldo() {
        System.out.print("Digite o novo saldo: ");
        double novoSaldo = inputUtils.lerDouble();
        contaService.alterarSaldoDb(conta.getId(), novoSaldo);
        conta.setSaldo(novoSaldo);
        System.out.println("Saldo atualizado com sucesso!");
    }
}
