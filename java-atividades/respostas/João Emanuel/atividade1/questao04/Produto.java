public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double calcularValorEstoque() { return preco * quantidade; }

    public void aplicarDesconto(double percentual) { if (percentual >= 0 && percentual <= 100) preco *= 1 - percentual / 100; }

    public void exibirProduto() { System.out.printf("%s | R$ %.2f | quantidade: %d | estoque: R$ %.2f%n", nome, preco, quantidade, calcularValorEstoque()); }
}
