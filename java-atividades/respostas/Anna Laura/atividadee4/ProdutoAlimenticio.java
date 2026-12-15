package atividadee4;

public class ProdutoAlimenticio extends Produto {

    // Atributo próprio
    private String validade;

    // Construtor
    public ProdutoAlimenticio(String nome, double preco, String validade) {
        super(nome, preco);
        this.validade = validade;
    }

    // Getter e Setter
    public String getValidade() {
        return validade;
    }

    public void setValidade(String validade) {
        this.validade = validade;
    }

    // Sobrescrevendo o método calcularDesconto
    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05;
    }
}