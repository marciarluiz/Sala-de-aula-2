public class ProdutoAlimento extends Produto {
    private String valorDeDados;

    public ProdutoAlimento(String nome, double preco, String valorDeDados) {
        super(nome, preco);
        this.valorDeDados = valorDeDados;
    }

    public String getValorDeDados() {
        return valorDeDados;
    }

    public void setValorDeDados(String valorDeDados) {
        this.valorDeDados = valorDeDados;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05;
    }

    @Override
    public void exibirDados() {
        System.out.println("=== Produto Alimento ===");
        super.exibirDados();
        System.out.println("Valor de dados: " + valorDeDados);
    }
}