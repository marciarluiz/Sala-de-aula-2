package exercicio4;
public class Produto {
    String nome;
    double preco;
    int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco -= preco * (percentual / 100.0);
        }
    }

    public void exibirProduto() {
        System.out.printf("Produto: %s | Preço: R$ %.2f | Qtd: %d | Valor em Estoque: R$ %.2f%n",
                nome, preco, quantidade, calcularValorEstoque());
    }
}