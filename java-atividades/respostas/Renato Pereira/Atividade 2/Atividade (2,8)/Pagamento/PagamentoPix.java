package Pagamento;
public class PagamentoPix extends Pagamento {

    private String chavePix;

    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    @Override
    public void pagamento() {
        System.out.println("Pagamento via Pix realizado");
    }

    @Override
    public void provante() {
        pagamento();
        System.out.println("Chave Pix: " + chavePix);
        super.provante();
    }
}
