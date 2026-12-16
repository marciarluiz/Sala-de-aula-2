package atividade1.exercicio4;

public class Notebook {
    public String nome;
    public double preco;
    public int quantidade;

    public Notebook(String nome, double preco, int quantidade) {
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
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$ " + preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Valor do estoque: R$ "
                + calcularValorEstoque());
    }
}

    

