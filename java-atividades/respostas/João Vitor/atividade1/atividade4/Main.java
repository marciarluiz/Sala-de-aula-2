public class Main {
    public static void main(String[] args) {
        Produto tablet = new Produto("Tablet", 1350.00, 7);
        Produto mochila = new Produto("Mochila", 189.90, 14);
        Produto garrafa = new Produto("Garrafa térmica", 64.50, 30);

        tablet.exibirProduto();
        mochila.exibirProduto();
        garrafa.exibirProduto();

        tablet.aplicarDesconto(20);
        tablet.exibirProduto();
    }
}
