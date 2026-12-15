package Atividade2.Exercicio4;

public class Produto {
    protected String nome;
    protected double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public double calcularDesconto() {
        return 0;
    }

    public void exibirPrecos() {
        double desconto = calcularDesconto();
        double precoFinal = preco - desconto;

        System.out.println("Produto: " + nome);
        System.out.println("Preço original: R$ " + preco);
        System.out.println("Desconto: R$ " + desconto);
        System.out.println("Preço final: R$ " + precoFinal);
    }
}

