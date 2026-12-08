package ex08;

public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150.0, "bruno@email.com");
        PagamentoCartao cartao = new PagamentoCartao(300.0, 3);

        pix.processarPagamento();
        pix.exibirComprovante();

        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}