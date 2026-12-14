package hotel;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Hospedagem hospedagem = new Hospedagem();
        ServicoPagamento pagamento = new ServicoPagamento();

        System.out.println("=== RESERVA DE HOTEL ===");
        System.out.print("Cidade: ");
        String cidade = sc.nextLine().trim();
        LocalDate checkIn = lerData(sc, "Data de check-in (dd/MM/aaaa): ");
        LocalDate checkOut = lerData(sc, "Data de check-out (dd/MM/aaaa): ");
        System.out.print("Quantidade de hóspedes: ");
        int hospedes = lerInt(sc);

        if (checkIn == null || checkOut == null || !checkOut.isAfter(checkIn) || hospedes <= 0) {
            System.out.println("Dados inválidos: confira as datas (check-out após check-in) e os hóspedes.");
            return;
        }

        List<Quarto> disponiveis = hospedagem.buscarDisponiveis(cidade, checkIn, checkOut, hospedes);
        if (disponiveis.isEmpty()) {
            System.out.println("Nenhum quarto disponível.");
            return;
        }
        System.out.println("\n===== QUARTOS DISPONÍVEIS =====");
        for (int i = 0; i < disponiveis.size(); i++) {
            Quarto q = disponiveis.get(i);
            System.out.printf("%d - %s, quarto %d | até %d hóspedes | R$ %.2f/diária%n",
                i + 1, q.hotel().nome(), q.numero(), q.capacidade(), q.diaria());
        }
        System.out.print("Escolha o quarto: ");
        int escolha = lerInt(sc);
        if (escolha < 1 || escolha > disponiveis.size()) {
            System.out.println("Opção inválida.");
            return;
        }

        System.out.print("Seu e-mail para confirmação: ");
        String email = sc.nextLine().trim();

        Reserva reserva = new Reserva(disponiveis.get(escolha - 1), checkIn, checkOut, hospedes, email);

        System.out.printf("%nDiárias: %d | Valor bruto: R$ %.2f%n", reserva.diarias(), reserva.valorBruto());
        if (reserva.desconto() > 0) {
            System.out.printf("Desconto de 10%% (mais de 5 diárias): -R$ %.2f%n", reserva.desconto());
        }
        System.out.printf("Total: R$ %.2f%n", reserva.valorTotal());

        FormaPagamento forma = null;
        while (forma == null) {
            System.out.println("\nForma de pagamento: 1-PIX  2-Cartão de crédito  3-Cartão de débito");
            System.out.print("Opção: ");
            int op = lerInt(sc);
            if (op >= 1 && op <= 3) forma = FormaPagamento.values()[op - 1];
            else System.out.println("Opção inválida.");
        }
        reserva.setFormaPagamento(forma);

        if (!pagamento.validar(forma, reserva.valorTotal(), sc)) {
            System.out.println("Pagamento recusado.");
            return;
        }

        hospedagem.registrar(reserva);
        System.out.println("\nReserva nº " + reserva.getCodigo() + " gerada.");
        System.out.println("Hospedagem registrada.");
        System.out.println("Confirmação enviada por e-mail para " + reserva.getEmailHospede() + ".");
        System.out.println("Reserva confirmada.");
    }

    private static LocalDate lerData(Scanner sc, String msg) {
        System.out.print(msg);
        try {
            return LocalDate.parse(sc.nextLine().trim(), FMT);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    private static int lerInt(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
