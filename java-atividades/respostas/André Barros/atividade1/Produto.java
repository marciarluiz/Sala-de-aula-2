public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome; this.preco = Math.max(0, preco); this.quantidade = Math.max(0, quantidade);
    }
    public double calcularValorEstoque() { return preco * quantidade; }
    public void aplicarDesconto(double percentual) {
        if (percentual >= 0 && percentual <= 100) preco *= (1 - percentual / 100.0);
    }
    public void exibirProduto() {
        System.out.printf("%s | R$ %.2f | %d un. | estoque: R$ %.2f%n", nome, preco, quantidade, calcularValorEstoque());
    }
    public static void main(String[] args) {
        Produto p1 = new Produto("Caderno", 18.50, 20);
        Produto p2 = new Produto("Caneta", 3.25, 50);
        Produto p3 = new Produto("Mochila", 120.00, 8);
        p3.aplicarDesconto(10);
        p1.exibirProduto(); p2.exibirProduto(); p3.exibirProduto();
    }
}
