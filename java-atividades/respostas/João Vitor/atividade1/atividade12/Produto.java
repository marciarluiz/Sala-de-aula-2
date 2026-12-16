// Atividade 12 - controle de estoque sem deixar a quantidade negativa
public class Produto {
    String nome;
    double preco;
    int quantidade;

    Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    void adicionarEstoque(int quantidade) {
        if (quantidade > 0) {
            this.quantidade += quantidade;
            System.out.println("Entraram " + quantidade + " unidade(s) de " + nome + ".");
        } else {
            System.out.println("Quantidade de entrada precisa ser positiva.");
        }
    }

    void retirarEstoque(int quantidade) {
        if (quantidade > 0 && quantidade <= this.quantidade) {
            this.quantidade -= quantidade;
            System.out.println("Saíram " + quantidade + " unidade(s) de " + nome + ".");
        } else {
            System.out.println("Retirada não permitida para " + nome + ": estoque insuficiente ou valor inválido.");
        }
    }

    void mostrarEstoque() {
        System.out.printf("%s (R$ %.2f): %d unidade(s) guardada(s).%n", nome, preco, quantidade);
    }
}
