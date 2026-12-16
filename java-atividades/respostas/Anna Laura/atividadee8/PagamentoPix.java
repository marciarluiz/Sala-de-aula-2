
package atividadee8;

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
    public void comprovante() {
        pagamento();
        super.comprovante();
        System.out.println("Chave Pix: " + chavePix);
    }
}
