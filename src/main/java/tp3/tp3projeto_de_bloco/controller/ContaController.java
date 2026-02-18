package tp3.tp3projeto_de_bloco.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import tp3.tp3projeto_de_bloco.models.Conta;
import tp3.tp3projeto_de_bloco.service.ContaService;

@Controller
@RequestMapping("/contas")
public class ContaController {

    private final ContaService contaService;

    public ContaController(ContaService contaService) {
        this.contaService = contaService;
    }

    @GetMapping
    public String listarContas(Model model) {
        model.addAttribute("contas", contaService.consultarContasDb());
        model.addAttribute("novaConta", new Conta());
        return "contas";
    }

    @PostMapping
    public String criarConta(@Valid @ModelAttribute Conta conta,
                             BindingResult result,
                             Model model) {

        if (result.hasErrors()) {
            model.addAttribute("contas", contaService.consultarContasDb());
            return "contas";
        }

        contaService.incluirContaDb(conta.getNome(), conta.getSaldo());
        return "redirect:/contas";
    }

    @PostMapping("/excluir/{id}")
    public String excluirConta(@PathVariable Long id) {
        contaService.excluirContaDb(id);
        return "redirect:/contas";
    }

    @PostMapping("/alterar/{id}")
    public String alterarSaldo(@PathVariable Long id, @RequestParam double saldo) {
        contaService.alterarSaldoDb(id, saldo);
        return "redirect:/contas";
    }
}