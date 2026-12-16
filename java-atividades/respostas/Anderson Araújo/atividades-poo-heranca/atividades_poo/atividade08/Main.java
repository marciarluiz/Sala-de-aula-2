public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150.00, "anderson@email.com");
        PagamentoCartao cartao = new PagamentoCartao(900.00, 3);

        pix.processarPagamento();
        pix.exibirComprovante();
        System.out.println();
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
