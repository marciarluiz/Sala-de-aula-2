// Atividade 4 - produto com valor em estoque e desconto percentual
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
            preco = preco - (preco * percentual / 100.0);
            System.out.printf("Desconto de %.0f%% aplicado em %s.%n", percentual, nome);
        } else {
            System.out.println("Percentual de desconto fora do intervalo aceito.");
        }
    }

    void exibirProduto() {
        System.out.printf("%s | R$ %.2f cada | %d un. | total em estoque: R$ %.2f%n",
                nome, preco, quantidade, calcularValorEstoque());
    }
}
