public class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    public int getNumeroParcelas() { return numeroParcelas; }
    public void setNumeroParcelas(int numeroParcelas) { this.numeroParcelas = numeroParcelas; }

    @Override
    public void realizarPagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void emitirComprovante() {
        super.emitirComprovante();
        System.out.println("Parcelas: " + numeroParcelas);
    }
}
