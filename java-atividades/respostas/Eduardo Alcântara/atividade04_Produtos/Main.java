public class Main {
    public static void main(String[] args) {
        ProdutoEletronico e1 = new ProdutoEletronico("Smartphone", 2000.00, 12);
        ProdutoEletronico e2 = new ProdutoEletronico("Fone Bluetooth", 300.00, 6);
        ProdutoAlimenticio a1 = new ProdutoAlimenticio("Arroz 5kg", 30.00, "15/12/2026");
        ProdutoAlimenticio a2 = new ProdutoAlimenticio("Leite 1L", 6.00, "20/08/2026");

        e1.exibirProduto();
        e2.exibirProduto();
        a1.exibirProduto();
        a2.exibirProduto();
    }
}
