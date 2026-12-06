public class Produto {
    String nome;
    double preco;
    int quantidade;

    Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    double calcularValorEstoque() {
        return preco * quantidade;
    }

    void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual < 100) {
            preco = preco - (preco * percentual / 100);
            System.out.println("Desconto de " + percentual + "% aplicado em " + nome);
        } else {
            System.out.println("Percentual inválido!");
        }
    }

    void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor em estoque: R$ " + calcularValorEstoque());
        System.out.println("--------------------");
    }
}
