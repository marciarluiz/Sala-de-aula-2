public class PagamentoPix extends Pagamento {
    private String chavePix;

    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    public String getChavePix() { return chavePix; }
    public void setChavePix(String chavePix) { this.chavePix = chavePix; }

    @Override
    public void realizarPagamento() {
        System.out.println("Pagamento via Pix realizado");
    }

    @Override
    public void emitirComprovante() {
        super.emitirComprovante();
        System.out.println("Chave Pix: " + chavePix);
    }
}
