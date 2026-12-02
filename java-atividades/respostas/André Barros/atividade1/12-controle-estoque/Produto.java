public class Produto {
    private String nome;
    private double preco;
    private int quantidade;
    public Produto(String nome, double preco, int quantidade) { this.nome = nome; this.preco = preco; this.quantidade = Math.max(0, quantidade); }
    public void adicionarEstoque(int quantidade) { if (quantidade > 0) this.quantidade += quantidade; }
    public void retirarEstoque(int quantidade) {
        if (quantidade <= 0) System.out.println("Informe uma quantidade positiva.");
        else if (quantidade > this.quantidade) System.out.println("Estoque insuficiente para " + nome + ".");
        else this.quantidade -= quantidade;
    }
    public void mostrarEstoque() { System.out.printf("%s — R$ %.2f, quantidade: %d%n", nome, preco, quantidade); }
    public static void main(String[] args) {
        Produto p1 = new Produto("Arroz", 28.90, 10);
        Produto p2 = new Produto("Feijão", 8.50, 15);
        p1.retirarEstoque(3); p1.adicionarEstoque(5); p2.retirarEstoque(20);
        p1.mostrarEstoque(); p2.mostrarEstoque();
    }
}
