public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150, "email@exemplo.com");
        PagamentoCartao cartao = new PagamentoCartao(600, 3);

        pix.realizarPagamento();
        pix.emitirComprovante();
        System.out.println();
        cartao.realizarPagamento();
        cartao.emitirComprovante();
    }
}
