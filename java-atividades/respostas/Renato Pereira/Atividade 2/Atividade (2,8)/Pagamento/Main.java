package Pagamento;
public class Main {

    public static void main(String[] args) {

        PagamentoPix pix = new PagamentoPix(150.00, "123456789");
        PagamentoCartao cartao = new PagamentoCartao(300.00, 3);

        System.out.println("=== PAGAMENTO PIX ===");
        pix.provante();

        System.out.println("\n=== PAGAMENTO CARTÃO ===");
        cartao.provante();
    }
}
