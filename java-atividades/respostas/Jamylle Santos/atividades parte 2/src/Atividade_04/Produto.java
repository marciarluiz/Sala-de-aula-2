package Atividade_04;

public class Produto {

    // Atributos privados
    private String nome;
    private double preco;

    // Construtor
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    // Getters e setters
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

    // Método para calcular desconto
    public double calcularDesconto() {
        return 0;
    }

    // Método para exibir informações
    public void exibirProduto() {
        System.out.println("Nome: " + nome);
        System.out.printf("Preço original: R$ %.2f%n", preco);
        System.out.printf("Desconto: R$ %.2f%n", calcularDesconto());
        System.out.printf("Preço final: R$ %.2f%n",
                preco - calcularDesconto());
    }
}
