package hotel;

public enum FormaPagamento {
    PIX("PIX"), CARTAO("Cartão de crédito"), DEBITO("Cartão de débito");

    private final String descricao;

    FormaPagamento(String d) { this.descricao = d; }

    @Override
    public String toString() { return descricao; }
}
