
class Produto {
    String nome;
    double preco;
    int quantidade;

    // Construtor
    Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Calcula o valor total do estoque
    double calcularValorEstoque() {
        return preco * quantidade;
    }

    // Aplica desconto em porcentagem
    void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco = preco - (preco * percentual / 100);
            System.out.println("Desconto aplicado!");
        } else {
            System.out.println("Percentual de desconto invalido.");
        }
    }

    // Exibe os dados do produto
    void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.println("Preco: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor em estoque: R$ " + calcularValorEstoque());
        System.out.println("-----------------");
    }
}

public class Atividade4 {
    public static void main(String[] args) {

        Produto p1 = new Produto("Notebook", 3500, 5);
        Produto p2 = new Produto("Mouse", 50, 30);
        Produto p3 = new Produto("Teclado", 120, 15);

        p1.exibirProduto();
        p2.exibirProduto();
        p3.exibirProduto();

        // Aplicando 10% de desconto no notebook
        p1.aplicarDesconto(10);

        p1.exibirProduto();
    }
}
