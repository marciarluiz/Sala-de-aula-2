package Atividade_08;

public class PagamentoPix extends Pagamento {

    private String chavePix;

    // Construtor
    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    // Getter e setter
    public String getChavePix() {
        return chavePix;
    }

    public void setChavePix(String chavePix) {
        this.chavePix = chavePix;
    }

    // Sobrescrita do método
    @Override
    public void realizarPagamento() {
        System.out.println("Pagamento via Pix realizado");
    }

    @Override
    public void exibirComprovante() {
        super.exibirComprovante();
        System.out.println("Chave Pix: " + chavePix);
    }
}
