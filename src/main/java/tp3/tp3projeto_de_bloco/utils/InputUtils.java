package tp3.tp3projeto_de_bloco.utils;

import java.io.InputStream;
import java.util.Scanner;

public class InputUtils {
    private final Scanner scanner;

    public InputUtils(InputStream inputStream) {
        this.scanner = new Scanner(inputStream);
    }

    public int lerInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número inteiro: ");
            }
        }
    }

    public long lerLong() {
        while (true) {
            try {
                return Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um número válido: ");
            }
        }
    }

    public double lerDouble() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida. Digite um valor numérico: ");
            }
        }
    }

    public String lerTexto() {
        String texto = scanner.nextLine().trim();
        while (texto.isEmpty()) {
            System.out.print("Entrada vazia. Digite novamente: ");
            texto = scanner.nextLine().trim();
        }
        return texto;
    }
}
