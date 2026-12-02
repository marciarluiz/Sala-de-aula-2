class Produto {
    private String nome; private double preco;
    public Produto(String nome, double preco) { this.nome = nome; this.preco = preco; }
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public double calcularDesconto() { return 0; }
    public void exibirProduto() { double d = calcularDesconto(); System.out.printf("%s — original R$ %.2f, desconto R$ %.2f, final R$ %.2f%n", nome, preco, d, preco-d); }
}
class ProdutoEletronico extends Produto {
    private int garantiaMeses;
    public ProdutoEletronico(String nome, double preco, int garantiaMeses) { super(nome, preco); this.garantiaMeses = garantiaMeses; }
    @Override public double calcularDesconto() { return getPreco() * 0.10; }
}
class ProdutoAlimenticio extends Produto {
    private String dataValidade;
    public ProdutoAlimenticio(String nome, double preco, String dataValidade) { super(nome, preco); this.dataValidade = dataValidade; }
    @Override public double calcularDesconto() { return getPreco() * 0.05; }
}
public class Main {
    public static void main(String[] args) {
        ProdutoEletronico p1 = new ProdutoEletronico("Fone", 150, 12), p2 = new ProdutoEletronico("Mouse", 90, 6);
        ProdutoAlimenticio p3 = new ProdutoAlimenticio("Café", 22, "12/2027"), p4 = new ProdutoAlimenticio("Biscoito", 8, "05/2027");
        p1.exibirProduto(); p2.exibirProduto(); p3.exibirProduto(); p4.exibirProduto();
    }
}
