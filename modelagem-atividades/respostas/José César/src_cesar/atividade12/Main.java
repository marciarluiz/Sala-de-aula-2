package atividade12;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Camiseta", 49.90, 20);
        Produto p2 = new Produto("Boné", 29.90, 10);

        p1.mostrarEstoque();
        p2.mostrarEstoque();

        p1.adicionarEstoque(15);
        p1.retirarEstoque(10);

        p2.retirarEstoque(5);
        p2.retirarEstoque(20); // deve falhar: estoque não pode ficar negativo

        p1.mostrarEstoque();
        p2.mostrarEstoque();
    }
}
