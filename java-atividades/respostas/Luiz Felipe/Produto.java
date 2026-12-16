package atividade2.exercicio4;

public class Produto {

    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public double calcularDesconto() {
        return 0;
    }

    public void exibirProduto() {
        double desconto = calcularDesconto();
        double precoFinal = preco - desconto;

        System.out.println("Produto: " + nome);
        System.out.println("Preço original: R$ " + preco);
        System.out.println("Desconto: R$ " + desconto);
        System.out.println("Preço final: R$ " + precoFinal);
    }

    public double getPreco() {
        return preco;
    }
}
