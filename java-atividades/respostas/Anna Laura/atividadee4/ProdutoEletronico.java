package atividadee4;

public class ProdutoEletronico extends Produto {

    // Atributo próprio
    private int garantiaMeses;

    // Construtor
    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    // Getter e Setter
    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        this.garantiaMeses = garantiaMeses;
    }

    // Sobrescrevendo o método calcularDesconto
    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10;
    }
}