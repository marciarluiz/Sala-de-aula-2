public class ProdutoEletronico extends Produto {
    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantiaMeses){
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
    public double calculartDesconto() {
        return getPreco() * 0.10; // 10% de desconto
    }
    @Override 
    public void exibirProduto() {
        super.exibirProduto();
        System.out.println("Garantia:" + garantiaMeses + "meses");
        double desconto = calcularDesconto();
        double precoFinal = getPreco() - desconto;
        System.out.println("Desconto: R$" + desconto);
        System.out.println("Preço Final: R$" + precoFinal);
    }
    
}
