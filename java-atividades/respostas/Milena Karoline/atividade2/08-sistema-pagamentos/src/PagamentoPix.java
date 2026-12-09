public class PagamentoPix extends Pagamento {
    private String chavePix;

    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento() {
        System.out.println("Pagamento via Pix realizado no valor de R$ " + getValor() + ".");
    }

    @Override
    public void exibirComprovante() {
        System.out.println("--- Comprovante Pix ---");
        System.out.println("Valor: R$ " + getValor());
        System.out.println("Chave Pix: " + chavePix);
    }
}
