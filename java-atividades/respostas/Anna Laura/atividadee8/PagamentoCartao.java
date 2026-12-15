
package atividadee8;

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
    public void comprovante() {
        pagamento();
        super.comprovante();
        System.out.println("Número de parcelas: " + numeroParcelas);
    }
}

