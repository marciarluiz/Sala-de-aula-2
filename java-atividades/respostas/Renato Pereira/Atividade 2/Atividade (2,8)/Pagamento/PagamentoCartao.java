package Pagamento;
public class PagamentoCartao extends Pagamento {

    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void pagamento() {
        System.out.println("Pagamento via cartão realizado");
    }

    @Override
    public void provante() {
        pagamento();
        System.out.println("Número de parcelas: " + numeroParcelas);
        super.provante();
    }
}
