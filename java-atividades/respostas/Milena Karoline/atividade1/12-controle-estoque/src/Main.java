public class Main {
    public static void main(String[] args) {
        Produto camiseta = new Produto("Camiseta", 49.9, 10);
        Produto calca = new Produto("Calca jeans", 129.9, 5);

        Estoque estoque = new Estoque("Loja Central");
        estoque.adicionarProduto(camiseta);
        estoque.adicionarProduto(calca);

        System.out.println("=== Controle de Estoque ===");
        estoque.mostrarEstoque();

        System.out.println("--- Movimentacoes ---");
        MovimentacaoEstoque entrada = new MovimentacaoEstoque("entrada", camiseta, 5, "08/12/2026");
        entrada.mostrarMovimentacao();
        entrada.registrar();

        MovimentacaoEstoque saida = new MovimentacaoEstoque("saida", calca, 2, "08/12/2026");
        saida.mostrarMovimentacao();
        saida.registrar();

        System.out.println("--- Tentativa de retirar mais que o estoque ---");
        MovimentacaoEstoque saidaExcesso = new MovimentacaoEstoque("saida", calca, 10, "08/12/2026");
        saidaExcesso.mostrarMovimentacao();
        saidaExcesso.registrar();

        System.out.println("--- Estoque final ---");
        estoque.mostrarEstoque();
    }
}
