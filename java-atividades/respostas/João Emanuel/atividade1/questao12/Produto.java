public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = Math.max(0, quantidade);
    }

    public void adicionarEstoque(int quantidade) { if (quantidade > 0) this.quantidade += quantidade; }

    public void retirarEstoque(int quantidade) { if (quantidade > 0 && quantidade <= this.quantidade) this.quantidade -= quantidade; else System.out.println("Retirada inválida"); }

    public void mostrarEstoque() { System.out.println("nome: " + nome + " | " + "preco: " + preco + " | " + "quantidade: " + quantidade); }
}
