public class Main {
    public static void main(String[] args) {
        ProdutoEletronico e1 = new ProdutoEletronico("Fone Bluetooth", 250.0, 12);
        ProdutoEletronico e2 = new ProdutoEletronico("Monitor 24", 900.0, 24);
        ProdutoAlimenticio a1 = new ProdutoAlimenticio("Arroz 5kg", 28.0, "10/08/2027");
        ProdutoAlimenticio a2 = new ProdutoAlimenticio("Cafe 500g", 22.0, "15/05/2027");

        e1.exibirProduto();
        e2.exibirProduto();
        a1.exibirProduto();
        a2.exibirProduto();
    }
}