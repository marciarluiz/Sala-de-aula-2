package sistemaProdutos;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", 2999.89, 9);
        Produto p2 = new Produto("Iphone 12", 1499.99, 4);
        Produto p3 = new Produto("Televisão 75'", 3500.55, 13);

        // System.out.println(p1.calcularValorEstoque());
        // System.out.println(p2.calcularValorEstoque());
        // System.out.println(p3.calcularValorEstoque());

        p1.exibirProdutos();
        p2.exibirProdutos();
        p3.exibirProdutos();
    }
}
