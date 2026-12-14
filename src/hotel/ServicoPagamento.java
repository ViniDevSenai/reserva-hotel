package hotel;

import java.util.Scanner;

// pagamento simulado, só pra validar o fluxo
public class ServicoPagamento {

    public boolean validar(FormaPagamento forma, double total, Scanner sc) {
        if (forma == FormaPagamento.PIX) {
            System.out.printf("Pague R$ %.2f via PIX. Confirmar pagamento? (s/n): ", total);
            return sc.nextLine().trim().equalsIgnoreCase("s");
        }
        System.out.print("Número do cartão (16 dígitos): ");
        return sc.nextLine().replaceAll("\\s", "").matches("\\d{16}");
    }
}
