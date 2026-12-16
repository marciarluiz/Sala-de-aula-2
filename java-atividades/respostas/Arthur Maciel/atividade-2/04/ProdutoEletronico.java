public class ProdutoEletronico extends Produto {
    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10;
    }

    @Override
    public void exibirProduto() {
        double desconto = calcularDesconto();
        double precoFinal = getPreco() - desconto;
        System.out.printf("Eletronico: %s (Garantia: %d meses) | Preco original: R$ %.2f | Desconto: R$ %.2f | Preco final: R$ %.2f%n",
                getNome(), garantiaMeses, getPreco(), desconto, precoFinal);
    }
}