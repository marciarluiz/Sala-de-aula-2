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
        System.out.println("--- Produto Eletrônico ---");
        System.out.println("Nome: " + getNome());
        System.out.println("Garantia: " + garantiaMeses + " meses");
        System.out.println("Preço original: R$ " + getPreco());
        System.out.println("Desconto: R$ " + calcularDesconto());
        System.out.println("Preço final: R$ " + (getPreco() - calcularDesconto()));
    }
}
