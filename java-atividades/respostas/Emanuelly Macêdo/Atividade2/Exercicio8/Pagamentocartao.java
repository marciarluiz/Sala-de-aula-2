package Atividade2.Exercicio8;

class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void pagamento() {
        System.out.println("Pagamento realizado no cartão!");
        System.out.println("Valor: R$ " + valor);
        System.out.println("Parcelas: " + numeroParcelas);
    }
}
