public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(420.00, "renan.santos@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1800.00, 6);
        pix.processarPagamento(); pix.exibirComprovante();
        cartao.processarPagamento(); cartao.exibirComprovante();
    }
}
