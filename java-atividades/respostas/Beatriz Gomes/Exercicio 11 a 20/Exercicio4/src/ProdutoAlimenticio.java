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
        return getPreco() * 0.05; // 5% de desconto
    }
    @Override 
    public void exibirProduto() {
        super.exibirProduto();
        System.out.println("Data Validade:" + dataValidade);
        double desconto = calcularDesconto();
        double precoFinal = getPreco() - desconto;
        System.out.println("Desconto: R$" + desconto);
        System.out.println("Preço Final: R$" + precoFinal);
    }

    
}
