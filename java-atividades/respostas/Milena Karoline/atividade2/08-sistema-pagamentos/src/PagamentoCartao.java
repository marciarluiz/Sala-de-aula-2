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
    public void processarPagamento() {
        System.out.println("Pagamento via cartão realizado no valor de R$ " + getValor() + " em " + numeroParcelas + " parcelas.");
    }

    @Override
    public void exibirComprovante() {
        System.out.println("--- Comprovante Cartão ---");
        System.out.println("Valor: R$ " + getValor());
        System.out.println("Parcelas: " + numeroParcelas);
        System.out.println("Valor por parcela: R$ " + (getValor() / numeroParcelas));
    }
}
