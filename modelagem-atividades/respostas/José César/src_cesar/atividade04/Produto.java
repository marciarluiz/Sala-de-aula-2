package atividade04;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public double calcularValorEstoque() {
        return preco * quantidade;
    }

    public void aplicarDesconto(double percentual) {
        if (percentual <= 0 || percentual > 100) {
            System.out.println("Percentual de desconto inválido.");
            return;
        }
        preco = preco - (preco * percentual / 100);
        System.out.printf("Desconto de %.1f%% aplicado em %s.%n", percentual, nome);
    }

    public void exibirProduto() {
        System.out.println("Produto: " + nome);
        System.out.printf("Preço: R$ %.2f%n", preco);
        System.out.println("Quantidade: " + quantidade);
        System.out.printf("Valor em estoque: R$ %.2f%n", calcularValorEstoque());
        System.out.println("-----");
    }
}
