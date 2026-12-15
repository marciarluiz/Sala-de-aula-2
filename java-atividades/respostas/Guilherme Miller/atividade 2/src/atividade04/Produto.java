package atividade04;

import java.util.Locale;

public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public double calcularDesconto() {
        return 0.0;
    }

    public void exibirInformacoes() {
        double desconto = calcularDesconto();
        Locale br = Locale.forLanguageTag("pt-BR");
        System.out.println("Produto: " + nome);
        System.out.println(String.format(br, "Preco original: R$ %.2f", preco));
        System.out.println(String.format(br, "Desconto: R$ %.2f", desconto));
        System.out.println(String.format(br, "Preco final: R$ %.2f", preco - desconto));
    }
}
