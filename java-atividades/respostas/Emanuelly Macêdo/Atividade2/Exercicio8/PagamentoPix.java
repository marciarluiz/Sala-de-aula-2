package Atividade2.Exercicio8;

public class PagamentoPix extends Pagamento {
    private String chavePix;

    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    @Override
    public void pagamento() {
        System.out.println("Pagamento realizado via Pix!");
        System.out.println("Valor: R$ " + valor);
        System.out.println("Chave Pix: " + chavePix);
    }
}
