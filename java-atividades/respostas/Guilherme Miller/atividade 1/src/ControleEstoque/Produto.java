package ControleEstoque;

public class Produto {
    public String nome;
    public double preco;
    public int quantidade;

    public Produto(
            String nome,
            double preco,
            int quantidade) {

        if (quantidade < 0) {
            System.out.println("Quantidade inválida!");
            return;
        }

        if (preco <= 0) {
            System.out.println("Preço inválido!");
            return;
        }

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void adicionarEstoque(int quantidadeEstoque) {
        if (quantidadeEstoque <= 0) {
            System.out.println("Estoque inválido!");
            return;
        }

        quantidade = quantidade + quantidadeEstoque;
    }

    public void retirarEstoque(int quantidadeEstoque) {
        if (quantidadeEstoque <= 0 || quantidadeEstoque > quantidade) {
            System.out.println("Estoque inválido!");
            return;
        }

        quantidade = quantidade - quantidadeEstoque;
    }

    public void mostrarEstoque() {
        System.out.println("===== ESTOQUE =====");
        System.out.println("Nome: " + this.nome);
        System.out.println("Preço: " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println();
    }
}
