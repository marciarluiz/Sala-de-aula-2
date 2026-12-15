package atividade08;

public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(180.00, "pedro@gmail.com");
        PagamentoCartao cartao = new PagamentoCartao(1200.00, 5);

        pix.processarPagamento();
        pix.comprovante();

        System.out.println();

        cartao.processarPagamento();
        cartao.comprovante();
    }
}