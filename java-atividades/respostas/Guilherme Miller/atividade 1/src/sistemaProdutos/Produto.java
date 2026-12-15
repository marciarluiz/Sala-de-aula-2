package sistemaProdutos;

public class Produto {
    public String nome;
    public double preco;
    public int quantidade;

    public Produto(
            String nome,
            double preco,
            int quantidade) {

        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // public void calcularValorEstoque(int percentualDesconto) {
    // double valorTotal = this.quantidade * this.preco;

    // if (percentualDesconto > 0) {
    // System.out.println(valorTotal - (valorTotal * (percentualDesconto / 100.0)));
    // }

    // System.out.println(this.quantidade * this.preco);
    // }

    public void exibirProdutos() {
        System.out.println("\n===== Produto =====");
        System.out.println("Nome: " + this.nome);
        System.out.println("preço: " + this.preco);
        System.out.println("Quantidade: " + this.quantidade);
        // System.out.println("Valor Total: " + calcularValorEstoque());
    }
}
