package atividade12;

public class Produto {

    String nome;
    double preco;
    int quantidade;

    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
        } else {
            System.out.println("Quantidade inválida!");
        }
    }

    public void retirarEstoque(int quantidade) {
        if (quantidade > 0 && quantidade <= this.quantidade) {
            this.quantidade -= quantidade;
        } else {
            System.out.println("Quantidade insuficiente ou inválida!");
        }
    }

    public void mostrarEstoque() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidade);
    }

    public static void main(String[] args) {

        Produto produto1 = new Produto();
        produto1.nome = "Teclado";
        produto1.preco = 100;
        produto1.quantidade = 10;

        Produto produto2 = new Produto();
        produto2.nome = "Mouse";
        produto2.preco = 50;
        produto2.quantidade = 20;

        produto1.adicionarEstoque(5);
        produto1.retirarEstoque(3);

        produto2.adicionarEstoque(10);
        produto2.retirarEstoque(5);

        produto1.mostrarEstoque();
        System.out.println();

        produto2.mostrarEstoque();
    }
}
