public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(250.00, "kevin@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1200.00, 3);

        pix.processarPagamento();
        pix.exibirComprovante();

        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
