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
        preco = preco - (preco * percentual / 100);
    }

    void exibirProduto() {
        System.out.println("Nome: " + nome);
        System.out.println("Preco: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor total em estoque: R$ " + calcularValorEstoque());
        System.out.println("--------------------");
    }

    public static void main(String[] args) {
        Produto produto1 = new Produto("Arroz", 25.00, 10);
        Produto produto2 = new Produto("Feijao", 8.50, 20);
        Produto produto3 = new Produto("Macarrao", 5.00, 15);

        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();

        System.out.println("Aplicando 10% de desconto no Arroz:");
        produto1.aplicarDesconto(10);
        produto1.exibirProduto();
    }
}
