public class PagamentoCartao extends Pagamento{
    
    
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas){
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void processarPagamento(){
        System.out.println("Pagamento pelo cartão realizado");
    }

    @Override 
    public void exibirComprovante(){
        double valor = getValor();
        System.out.println("Comprovante de Pagamento");
        System.out.println("Pagamento no valor de : " + valor);
        System.out.println("Parcelado em : " + numeroParcelas + " Meses.");
    }
}
