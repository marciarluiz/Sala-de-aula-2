public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void adicionarEstoque(int qtd) {
        if (qtd > 0) {
            quantidade += qtd;
            System.out.println("Entraram " + qtd + " unidade(s) de " + nome + ".");
        }
    }

    public void retirarEstoque(int qtd) {
        if (qtd > 0 && qtd <= quantidade) {
            quantidade -= qtd;
            System.out.println("Saíram " + qtd + " unidade(s) de " + nome + ".");
        } else {
            System.out.println("Retirada negada: não há " + qtd + " unidade(s) de " + nome + " em estoque.");
        }
    }

    public void mostrarEstoque() {
        System.out.printf("%s | R$ %.2f | %d unidade(s) guardada(s)%n", nome, preco, quantidade);
    }
}
