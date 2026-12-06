public class Main {
    public static void main(String[] args) {
        ProdutoEletronico e1 = new ProdutoEletronico("Notebook", 3500.00, 12);
        ProdutoEletronico e2 = new ProdutoEletronico("Celular", 2000.00, 24);
        ProdutoAlimenticio a1 = new ProdutoAlimenticio("Arroz 5kg", 20.00, "2027-01-01");
        ProdutoAlimenticio a2 = new ProdutoAlimenticio("Leite 1L", 8.00, "2026-12-20");

        e1.exibirProduto();
        e2.exibirProduto();
        a1.exibirProduto();
        a2.exibirProduto();
    }
}
