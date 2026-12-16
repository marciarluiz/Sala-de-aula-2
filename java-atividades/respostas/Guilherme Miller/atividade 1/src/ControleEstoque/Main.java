package ControleEstoque;

public class Main {
    public static void main(String args[]) {
        Produto p1 = new Produto("Iphone 11", 1900, 12);
        Produto p2 = new Produto("Iphone 13", 2100, 45);

        p1.adicionarEstoque(12);
        p2.retirarEstoque(41);

        p1.mostrarEstoque();
        p2.mostrarEstoque();
    }
}
