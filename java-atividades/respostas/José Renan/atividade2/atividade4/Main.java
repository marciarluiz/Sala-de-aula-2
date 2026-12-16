public class Main {
    public static void main(String[] args) {
        ProdutoEletronico tv = new ProdutoEletronico("Smart TV 43 polegadas", 2400.00, 24);
        ProdutoEletronico tablet = new ProdutoEletronico("Tablet", 1100.00, 12);
        ProdutoAlimenticio cafe = new ProdutoAlimenticio("Café torrado 500g", 28.00, "10/08/2027");
        ProdutoAlimenticio queijo = new ProdutoAlimenticio("Queijo coalho", 45.00, "20/01/2027");
        tv.exibirProduto();
        tablet.exibirProduto();
        cafe.exibirProduto();
        queijo.exibirProduto();
    }
}
