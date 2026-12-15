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
        System.out.println("--- Produto Alimentício ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Data de validade: " + dataValidade);
        System.out.println("Preço original: R$ " + getPreco());
        System.out.println("Desconto: R$ " + calcularDesconto());
        System.out.println("Preço final: R$ " + (getPreco() - calcularDesconto()));
    }
}
