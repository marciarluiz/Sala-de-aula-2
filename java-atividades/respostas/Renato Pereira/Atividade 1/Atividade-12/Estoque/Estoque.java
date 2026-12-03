package Estoque;
public class Estoque {
    String nome;
    double preco;
    int quantidade;

    // Construtor
    public Estoque(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Método para adicionar ao estoque
    public void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
            System.out.println("Produtos adicionados ao estoque!");
        } else {
            System.out.println("Quantidade inválida!");
        }
    }

    // Método para retirar do estoque
    public void retirarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida!");
        } else if (quantidade <= this.quantidade) {
            this.quantidade -= quantidade;
            System.out.println("Produtos retirados do estoque!");
        } else {
            System.out.println("Estoque insuficiente!");
        }
    }

    // Método para mostrar o estoque
    public void mostrarEstoque() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("----------------------");
    }
}
