package atividade08;

public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(250.00, "welligton@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1200.00, 6);

        pix.processarPagamento();
        pix.exibirComprovante();
        System.out.println("--------------------");
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
