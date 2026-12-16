public class PagamentoPix extends Pagamento{
    
    private String chavePix;

    public PagamentoPix(double valor, String chavePix){
        super(valor);
        this.chavePix = chavePix;
    }

    @Override
    public void processarPagamento(){
        System.out.println("Pagamento via Pix realizado");
    }

    @Override 
    public void exibirComprovante(){
        double valor = getValor();
        System.out.println("Comprovante de Pagamento");
        System.out.println("Pagamento no valor de : " + valor);
        System.out.println("Na chave pix : " + chavePix);
    }
}
