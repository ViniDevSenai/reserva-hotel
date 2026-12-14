package hotel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Hospedagem {
    private final List<Quarto> quartos = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();

    public Hospedagem() {
        Hotel bh1 = new Hotel(1, "Hotel Savassi", "Belo Horizonte");
        Hotel bh2 = new Hotel(2, "Hotel Pampulha", "Belo Horizonte");
        Hotel sp = new Hotel(3, "Hotel Paulista", "São Paulo");
        quartos.add(new Quarto(101, bh1, 2, 250.00));
        quartos.add(new Quarto(102, bh1, 4, 380.00));
        quartos.add(new Quarto(201, bh2, 2, 210.00));
        quartos.add(new Quarto(202, bh2, 3, 290.00));
        quartos.add(new Quarto(301, sp, 2, 320.00));
        quartos.add(new Quarto(302, sp, 5, 520.00));
    }

    public List<Quarto> buscarDisponiveis(String cidade, LocalDate in, LocalDate out, int hospedes) {
        return quartos.stream()
            .filter(q -> q.hotel().cidade().equalsIgnoreCase(cidade))
            .filter(q -> q.capacidade() >= hospedes)
            .filter(q -> reservas.stream().noneMatch(r -> r.conflitaCom(q, in, out)))
            .toList();
    }

    public void registrar(Reserva r) { reservas.add(r); }
}
