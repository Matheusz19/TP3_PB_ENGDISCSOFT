package tp3.tp3projeto_de_bloco.models;

import jakarta.persistence.*;
import lombok.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "contas")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Conta {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 100, message = "Nome muito grande")
    private String nome;
    @PositiveOrZero(message = "Saldo não pode ser negativo")
    private double saldo;
}
