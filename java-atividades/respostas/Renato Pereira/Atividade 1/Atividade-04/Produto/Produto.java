package Produto;
public class Produto {

    // Atributos
    String nome;
    double preco;
    int quantidade;

    // Construtor
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Método calcularValorEstoque
    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    // Método aplicarDesconto
    public void aplicarDesconto(double percentual) {
        if (percentual > 0 && percentual <= 100) {
            preco = preco - (preco * percentual / 100);
            System.out.println("Desconto aplicado com sucesso!");
        } else {
            System.out.println("Percentual de desconto inválido!");
        }
    }

    // Método exibirProduto
    public void exibirProduto() {
        System.out.println("Nome: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor total do estoque: R$ " + calcularValorEstoque());
    }
}

