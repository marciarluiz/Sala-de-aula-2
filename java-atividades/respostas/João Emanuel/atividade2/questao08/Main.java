public class Main {
    public static void main(String[] args) {
        PagamentoPix p = new PagamentoPix(75, "exemplo@teste.com");
        PagamentoCartao c = new PagamentoCartao(150, 3);
        p.processarPagamento(); p.exibirComprovante();
        c.processarPagamento(); c.exibirComprovante();
    }
}
