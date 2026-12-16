package atividade12;

public class Produto {
    String nome;
    double preco;
    int quantidade;

    void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
            System.out.println("Adicionadas " + quantidade + " unidades de " + nome + ".");
        } else {
            System.out.println("Quantidade inválida para entrada.");
        }
    }

    void retirarEstoque(int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade inválida para saída.");
        } else if (quantidade > this.quantidade) {
            System.out.println("Estoque insuficiente de " + nome + ". Disponível: " + this.quantidade);
        } else {
            this.quantidade -= quantidade;
            System.out.println("Retiradas " + quantidade + " unidades de " + nome + ".");
        }
    }

    void mostrarEstoque() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Quantidade em estoque: " + quantidade);
        System.out.println("--------------------");
    }
}
