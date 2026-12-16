class Produto {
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

    // desafio: desconto percentual
    void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco -= preco * percentual / 100;
        } else {
            System.out.println("Percentual inválido.");
        }
    }

    void exibirProduto() {
        System.out.printf("Produto: %s | Preço: R$ %.2f | Qtd: %d | Valor em estoque: R$ %.2f%n",
                nome, preco, quantidade, calcularValorEstoque());
    }
}

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Notebook", 3500.00, 5);
        Produto p2 = new Produto("Mouse", 80.00, 40);
        Produto p3 = new Produto("Teclado", 150.00, 25);

        p1.exibirProduto();
        p2.exibirProduto();
        p3.exibirProduto();

        System.out.println("\nAplicando 10% de desconto no Notebook:");
        p1.aplicarDesconto(10);
        p1.exibirProduto();
    }
}
