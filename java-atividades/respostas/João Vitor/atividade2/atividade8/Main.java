/*
 * Atividade 8 - Um pagamento no Pix e outro no cartão.
 */
public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(589.90, "joao.vitor.maciel@email.com");
        PagamentoCartao cartao = new PagamentoCartao(2740.00, 5);

        pix.processarPagamento();
        pix.exibirComprovante();

        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
