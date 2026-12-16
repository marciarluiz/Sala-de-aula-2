public class Produto {
    private String nome;
    private double preco;
    public Produto(String nome, double preco) { this.nome = nome; this.preco = preco; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public double calcularDesconto() { return 0; }
    public void exibirProduto() {
        double desconto = calcularDesconto();
        System.out.printf("%s | de R$ %.2f por R$ %.2f (desconto de R$ %.2f)%n",
                nome, preco, preco - desconto, desconto);
    }
}
