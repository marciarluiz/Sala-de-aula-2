package Atividade_04;

public class ProdutoEletronico extends Produto {

    private int garantiaMeses;

    // Construtor
    public ProdutoEletronico(String nome, double preco,
                            int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    // Desconto de 10%
    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10;
    }

    @Override
    public void exibirProduto() {
        super.exibirProduto();
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }
}
