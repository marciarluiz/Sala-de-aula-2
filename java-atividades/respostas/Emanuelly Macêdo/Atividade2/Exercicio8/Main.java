package Atividade2.Exercicio8;

public class Main {
    public static void main(String[] args) {
        PagamentoPix pix =
                new PagamentoPix(100, "123456789");

        PagamentoCartao cartao =
                new PagamentoCartao(300, 3);

        pix.pagamento();
        cartao.pagamento();
    }
}
