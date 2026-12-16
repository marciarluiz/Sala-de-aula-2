public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(120.0, "arthur@email.com");
        PagamentoCartao cartao = new PagamentoCartao(360.0, 3);

        pix.processarPagamento();
        pix.exibirComprovante();

        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}