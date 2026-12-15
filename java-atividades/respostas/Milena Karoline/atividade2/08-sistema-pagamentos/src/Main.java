public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150.0, "milena@email.com");
        PagamentoCartao cartao = new PagamentoCartao(600.0, 3);

        pix.processarPagamento();
        pix.exibirComprovante();
        System.out.println();
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
