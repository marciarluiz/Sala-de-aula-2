public class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    public int getNumeroParcelas() {
        return numeroParcelas;
    }

    public void setNumeroParcelas(int numeroParcelas) {
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void pagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void comprovante() {
        System.out.println("=== Comprovante Cartão ===");
        pagamento();
        super.comprovante();
        System.out.println("Parcelas: " + numeroParcelas + "x");
    }
}