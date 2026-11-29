public class Main {
    public static void main(String[] args) {
        // Criando os objetos individualmente, sem vetores ou listas
        PagamentoPix pix = new PagamentoPix(150.50, "beatriz@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1200.00, 5);

        pix.exibirComprovante();
        
        System.out.println();
        
        cartao.exibirComprovante();
    }
}
