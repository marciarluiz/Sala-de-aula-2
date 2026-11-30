public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(250.00, "vinicyus@email.com");
        PagamentoCartao cartao = new PagamentoCartao(900.00, 3);

        pix.processarPagamento();
        pix.comprovante();
        System.out.println();
        cartao.processarPagamento();
        cartao.comprovante();
    }
}
