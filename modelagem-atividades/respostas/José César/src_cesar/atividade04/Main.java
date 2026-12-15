package atividade04;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", 3500.00, 5);
        Produto p2 = new Produto("Mouse", 80.00, 30);
        Produto p3 = new Produto("Teclado", 150.00, 20);

        p1.exibirProduto();
        p2.exibirProduto();
        p3.exibirProduto();

        // Desafio: desconto percentual
        p1.aplicarDesconto(10);
        p1.exibirProduto();
    }
}
