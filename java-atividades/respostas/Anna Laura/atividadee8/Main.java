
package atividadee8;

public class Main {
    public static void main(String[] args) {

        PagamentoPix pix = new PagamentoPix(
            150.00, "anna@email.com"
        );

        PagamentoCartao cartao = new PagamentoCartao(
            300.00, 3
        );

        System.out.println("=== PAGAMENTO PIX ===");
        pix.comprovante();

        System.out.println("\n=== PAGAMENTO CARTÃO ===");
        cartao.comprovante();
    }
}
