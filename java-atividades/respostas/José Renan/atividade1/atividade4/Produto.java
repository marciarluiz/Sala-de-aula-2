public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual <= 0 || percentual >= 100) {
            System.out.println("Percentual de desconto fora do intervalo permitido.");
            return;
        }
        preco -= preco * percentual / 100.0;
        System.out.printf("%s recebeu %.0f%% de desconto.%n", nome, percentual);
    }

    public void exibirProduto() {
        System.out.printf("%s | unidade: R$ %.2f | qtd.: %d | total: R$ %.2f%n",
                nome, preco, quantidade, calcularValorEstoque());
    }
}
