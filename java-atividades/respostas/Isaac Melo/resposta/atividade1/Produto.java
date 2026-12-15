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

    void exibirProduto() {
        System.out.println("Produto: " + nome + ", preço: R$ " + preco + ", quantidade: " + quantidade + ", valor em estoque: R$ " + calcularValorEstoque());
    }

    void aplicarDesconto(double percentual) {
        preco = preco - (preco * percentual / 100);
    }

    public static void main(String[] args) {
        Produto produto1 = new Produto("Notebook", 3500.0, 5);
        Produto produto2 = new Produto("Mouse", 80.0, 20);
        Produto produto3 = new Produto("Teclado", 150.0, 10);

        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();

        produto1.aplicarDesconto(10);
        produto1.exibirProduto();
    }
}