public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public double getPreco() { return preco; }

    public double calcularDesconto() { return 0; }

    public void exibirProduto() { double desconto = calcularDesconto(); System.out.printf("%s | original: R$ %.2f | desconto: R$ %.2f | final: R$ %.2f%n", nome, preco, desconto, preco - desconto); }
}
