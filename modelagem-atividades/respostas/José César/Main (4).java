public class Main {
    public static void main(String[] args) {
        ProdutoEletronico e1 = new ProdutoEletronico("Fone Bluetooth", 200, 12);
        ProdutoEletronico e2 = new ProdutoEletronico("Mouse", 80, 6);
        ProdutoAlimenticio a1 = new ProdutoAlimenticio("Arroz 5kg", 30, "10/12/2027");
        ProdutoAlimenticio a2 = new ProdutoAlimenticio("Feijão 1kg", 9, "05/06/2027");

        e1.exibirProduto();
        System.out.println();
        e2.exibirProduto();
        System.out.println();
        a1.exibirProduto();
        System.out.println();
        a2.exibirProduto();
    }
}
