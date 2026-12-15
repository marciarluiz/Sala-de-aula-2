package Atividade_08;

public class Main {
    public static void main(String[] args) {

        // Criando os objetos
        PagamentoPix pix =
                new PagamentoPix(150, "exemplo@email.com");

        PagamentoCartao cartao =
                new PagamentoCartao(600, 3);

        // Pagamento via Pix
        System.out.println("PAGAMENTO PIX");

        pix.realizarPagamento();
        pix.exibirComprovante();

        System.out.println("--------------------");

        // Pagamento via cartão
        System.out.println("PAGAMENTO CARTÃO");

        cartao.realizarPagamento();
        cartao.exibirComprovante();
    }
}
