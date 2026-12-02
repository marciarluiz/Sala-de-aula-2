class Pagamento {
    private double valor;
    public Pagamento(double valor) { if (valor <= 0) throw new IllegalArgumentException("Valor deve ser positivo."); this.valor = valor; }
    public double getValor() { return valor; }
    public void processarPagamento() { System.out.println("Pagamento processado."); }
    public void exibirComprovante() { System.out.printf("Valor: R$ %.2f%n", valor); }
}
class PagamentoPix extends Pagamento {
    private String chavePix;
    public PagamentoPix(double valor, String chavePix) { super(valor); this.chavePix = chavePix; }
    @Override public void processarPagamento() { System.out.println("Pagamento via Pix realizado"); }
    @Override public void exibirComprovante() { super.exibirComprovante(); System.out.println("Chave: " + chavePix); }
}
class PagamentoCartao extends Pagamento {
    private int numeroParcelas;
    public PagamentoCartao(double valor, int numeroParcelas) { super(valor); this.numeroParcelas = Math.max(1, numeroParcelas); }
    @Override public void processarPagamento() { System.out.println("Pagamento via cartão realizado"); }
    @Override public void exibirComprovante() { super.exibirComprovante(); System.out.println("Parcelas: " + numeroParcelas); }
}
public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(75.50, "andre@email.com"); pix.processarPagamento(); pix.exibirComprovante();
        PagamentoCartao cartao = new PagamentoCartao(300, 3); cartao.processarPagamento(); cartao.exibirComprovante();
    }
}
