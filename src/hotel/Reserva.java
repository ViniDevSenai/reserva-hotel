package hotel;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {
    public static final int DIARIAS_PARA_DESCONTO = 5;
    public static final double DESCONTO = 0.10;

    private static int contador = 0;

    private final int codigo;
    private final Quarto quarto;
    private final LocalDate checkIn;
    private final LocalDate checkOut;
    private final int hospedes;
    private final String emailHospede;
    private FormaPagamento formaPagamento;

    public Reserva(Quarto quarto, LocalDate checkIn, LocalDate checkOut, int hospedes, String emailHospede) {
        this.codigo = ++contador;
        this.quarto = quarto;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.hospedes = hospedes;
        this.emailHospede = emailHospede;
    }

    public long diarias() { return ChronoUnit.DAYS.between(checkIn, checkOut); }

    public double valorBruto() { return diarias() * quarto.diaria(); }

    public double desconto() {
        return diarias() > DIARIAS_PARA_DESCONTO ? valorBruto() * DESCONTO : 0.0;
    }

    public double valorTotal() { return valorBruto() - desconto(); }

    // conflita se um período começa antes do outro terminar
    public boolean conflitaCom(Quarto q, LocalDate in, LocalDate out) {
        return quarto.equals(q) && in.isBefore(checkOut) && out.isAfter(checkIn);
    }

    public int getCodigo() { return codigo; }
    public Quarto getQuarto() { return quarto; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }
    public int getHospedes() { return hospedes; }
    public String getEmailHospede() { return emailHospede; }
    public FormaPagamento getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(FormaPagamento f) { this.formaPagamento = f; }
}
