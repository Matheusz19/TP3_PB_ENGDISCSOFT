package tp3.tp3projeto_de_bloco.cli;

import tp3.tp3projeto_de_bloco.models.Conta;
import tp3.tp3projeto_de_bloco.service.ContaService;
import tp3.tp3projeto_de_bloco.utils.InputUtils;

import java.util.*;

public class MenuPrincipal {
    private final ContaService contaService;
    private final InputUtils inputUtils;

    public MenuPrincipal(ContaService contaService) {
        this.contaService = contaService;
        this.inputUtils = new InputUtils(System.in);
    }

    public void exibir() {
        int opcao;
        do {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Consultar todas as contas");
            System.out.println("2. Incluir nova conta");
            System.out.println("3. Consultar conta específica");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            opcao = inputUtils.lerInt();

            switch (opcao) {
                case 1 -> consultarContas();
                case 2 -> incluirConta();
                case 3 -> consultarConta();
                case 0 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opção inválida, tente novamente.");
            }
        } while (opcao != 0);
    }

    private void consultarContas() {
        List<Conta> contas = contaService.consultarContasDb();
        if (contas.isEmpty()) {
            System.out.println("Nenhuma conta encontrada.");
        } else {
            contas.forEach(System.out::println);
        }
    }

    private void incluirConta() {
        System.out.print("Digite o nome do titular: ");
        String nome = inputUtils.lerTexto();

        System.out.print("Digite o saldo inicial: ");
        double saldo = inputUtils.lerDouble();

        Conta nova = contaService.incluirContaDb(nome, saldo);
        System.out.println("Conta criada com sucesso: " + nova);
    }

    private void consultarConta() {
        System.out.print("Digite o ID da conta: ");
        long id = inputUtils.lerLong();

        Optional<Conta> contaOpt = contaService.consultarContaDb(id);
        if (contaOpt.isPresent()) {
            new MenuConta(contaService, contaOpt.get()).exibir();
        } else {
            System.out.println("Conta não encontrada.");
        }
    }
}
