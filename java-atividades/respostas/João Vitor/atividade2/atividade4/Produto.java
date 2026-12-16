/*
 * Atividade 4 - Sistema de Produtos
 * Autor: João Vitor Pereira Maciel
 */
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

    // Produto comum não tem desconto; as subclasses definem o percentual.
    public double calcularDesconto() {
        return 0.0;
    }

    public void exibirProduto() {
        double desconto = calcularDesconto();
        System.out.printf("%s%n   preço: R$ %.2f | desconto: R$ %.2f | final: R$ %.2f%n",
                nome, preco, desconto, preco - desconto);
    }
}
