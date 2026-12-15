public class Main {
    public static void main(String[] args) {
        ProdutoEletronico notebook = new ProdutoEletronico("Notebook", 3000.0, 12);
        ProdutoEletronico smartphone = new ProdutoEletronico("Smartphone", 2000.0, 24);
        ProdutoAlimenticio arroz = new ProdutoAlimenticio("Arroz", 25.0, "31/12/2026");
        ProdutoAlimenticio chocolate = new ProdutoAlimenticio("Chocolate", 10.0, "15/06/2026");

        notebook.exibirProduto();
        System.out.println();
        smartphone.exibirProduto();
        System.out.println();
        arroz.exibirProduto();
        System.out.println();
        chocolate.exibirProduto();
    }
}
