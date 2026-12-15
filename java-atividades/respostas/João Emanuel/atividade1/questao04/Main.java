public class Main {
    public static void main(String[] args) {
        Produto a = new Produto("Caderno", 15, 10);
        Produto b = new Produto("Caneta", 3, 30);
        Produto c = new Produto("Mochila", 80, 5);
        a.aplicarDesconto(10);
        a.exibirProduto(); b.exibirProduto(); c.exibirProduto();
    }
}
