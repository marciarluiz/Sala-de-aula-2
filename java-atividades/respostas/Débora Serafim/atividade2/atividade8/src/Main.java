public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150.00, "maria@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1200.00, 6);

        pix.comprovante();
        System.out.println();
        cartao.comprovante();
    }
}
