package exercicio12;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto();
        p1.nome = "Arroz 5kg";
        p1.preco = 28.50;
        p1.quantidade = 50;

        Produto p2 = new Produto();
        p2.nome = "Feijão 1kg";
        p2.preco = 8.90;
        p2.quantidade = 10;

        p1.mostrarEstoque();
        p1.adicionarEstoque(20);
        p1.retirarEstoque(15);
        p1.mostrarEstoque();

        System.out.println("---");

        p2.mostrarEstoque();
        p2.retirarEstoque(15); // Testa a regra para não ficar negativo
        p2.retirarEstoque(4);
        p2.mostrarEstoque();
    }
}