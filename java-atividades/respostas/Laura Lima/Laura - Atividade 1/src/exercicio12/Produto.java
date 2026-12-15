package exercicio12;

public class Produto {
    String nome;
    double preco;
    int quantidade;

    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            quantidade += qtd;
            System.out.println(qtd + " unidade(s) de '" + nome + "' adicionada(s) ao estoque.");
        } else {
            System.out.println("Quantidade inválida para adição.");
        }
    }

    public void retirarEstoque(int qtd) {
        if (qtd > 0 && qtd <= quantidade) {
            quantidade -= qtd;
            System.out.println(qtd + " unidade(s) de '" + nome + "' retirada(s) do estoque.");
        } else {
            System.out.println("Erro: Estoque insuficiente de '" + nome + "' ou quantidade inválida.");
        }
    }

    public void mostrarEstoque() {
        System.out.printf("Produto: %s | Preço: R$ %.2f | Quantidade em estoque: %d%n", nome, preco, quantidade);
    }
}