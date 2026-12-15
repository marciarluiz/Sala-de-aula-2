public class Main {
    public static void main(String[] args) {
        ProdutoEletronico e1 = new ProdutoEletronico("Fone", 120, 12);
        ProdutoEletronico e2 = new ProdutoEletronico("Mouse", 80, 6);
        ProdutoAlimenticio a1 = new ProdutoAlimenticio("Arroz", 25, "20/06/2027");
        ProdutoAlimenticio a2 = new ProdutoAlimenticio("Leite", 6, "15/01/2027");
        e1.exibirProduto(); e2.exibirProduto(); a1.exibirProduto(); a2.exibirProduto();
    }
}
