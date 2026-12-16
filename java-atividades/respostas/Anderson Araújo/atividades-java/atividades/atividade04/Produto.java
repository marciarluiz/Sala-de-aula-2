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

    // desafio
    public void aplicarDesconto(double percentual) {
        if (percentual < 0 || percentual > 100) {
            System.out.println("Percentual inválido.");
            return;
        }
        preco -= preco * percentual / 100;
    }

    public void exibirProduto() {
        System.out.printf("Produto: %s | Preço: R$ %.2f | Quantidade: %d | Valor em estoque: R$ %.2f%n",
                nome, preco, quantidade, calcularValorEstoque());
    }

    public static void main(String[] args) {
        Produto p1 = new Produto("Teclado", 120.00, 10);
        Produto p2 = new Produto("Mouse", 60.00, 25);
        Produto p3 = new Produto("Monitor", 900.00, 5);

        p1.exibirProduto();
        p2.exibirProduto();
        p3.exibirProduto();

        System.out.println("\nAplicando 10% de desconto no Monitor:");
        p3.aplicarDesconto(10);
        p3.exibirProduto();
    }
}
