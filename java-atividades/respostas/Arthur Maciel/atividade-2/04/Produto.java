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

    public void exibirProduto() {
        double desconto = calcularDesconto();
        double precoFinal = preco - desconto;
        System.out.printf("Produto: %s | Preco original: R$ %.2f | Desconto: R$ %.2f | Preco final: R$ %.2f%n",
                nome, preco, desconto, precoFinal);
    }
}