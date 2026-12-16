class Produto2 {
    String nome;
    double preco;
    int quantidade;

    void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            quantidade += qtd;
            System.out.println("Entrada de " + qtd + " un. de " + nome + ".");
        } else {
            System.out.println("Quantidade inválida para entrada.");
        }
    }

    void retirarEstoque(int qtd) {
        if (qtd <= 0) {
            System.out.println("Quantidade inválida para saída.");
        } else if (qtd > quantidade) {
            System.out.println("Estoque insuficiente de " + nome + " (disponível: " + quantidade + ").");
        } else {
            quantidade -= qtd;
            System.out.println("Saída de " + qtd + " un. de " + nome + ".");
        }
    }

    void mostrarEstoque() {
        System.out.printf("%s | Preço: R$ %.2f | Estoque: %d%n", nome, preco, quantidade);
    }
}

public class Main {
    public static void main(String[] args) {
        Produto2 p1 = new Produto2();
        p1.nome = "Caderno"; p1.preco = 15.90; p1.quantidade = 30;
        Produto2 p2 = new Produto2();
        p2.nome = "Caneta"; p2.preco = 3.50; p2.quantidade = 10;

        p1.mostrarEstoque();
        p2.mostrarEstoque();

        p1.adicionarEstoque(20);
        p1.retirarEstoque(15);
        p2.retirarEstoque(10);
        p2.retirarEstoque(1); // estoque ficaria negativo

        System.out.println();
        p1.mostrarEstoque();
        p2.mostrarEstoque();
    }
}
