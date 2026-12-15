package Atividade_08;

public class PagamentoCartao extends Pagamento {

    private int numeroParcelas;

    // Construtor
    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    // Getter e setter
    public int getNumeroParcelas() {
        return numeroParcelas;
    }

    public void setNumeroParcelas(int numeroParcelas) {
        this.numeroParcelas = numeroParcelas;
    }

    // Sobrescrita do método
    @Override
    public void realizarPagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void exibirComprovante() {
        super.exibirComprovante();
        System.out.println("Número de parcelas: " + numeroParcelas);
    }
}
