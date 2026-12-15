package exercicio8;

public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150.00, "laura@email.com");
        PagamentoCartao cartao = new PagamentoCartao(600.00, 3);

        pix.processarPagamento();
        pix.exibirComprovante();

        System.out.println("---");

        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}