public class ProdutoAlimenticio extends Produto {
    private String dataValidade;

    public ProdutoAlimenticio(String nome, double preco, String dataValidade) {
        super(nome, preco);
        this.dataValidade = dataValidade;
    }

    public String getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(String dataValidade) {
        this.dataValidade = dataValidade;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05;
    }

    @Override
    public void exibirProduto() {
        double desconto = calcularDesconto();
        double precoFinal = getPreco() - desconto;
        System.out.printf("Alimenticio: %s (Validade: %s) | Preco original: R$ %.2f | Desconto: R$ %.2f | Preco final: R$ %.2f%n",
                getNome(), dataValidade, getPreco(), desconto, precoFinal);
    }
}