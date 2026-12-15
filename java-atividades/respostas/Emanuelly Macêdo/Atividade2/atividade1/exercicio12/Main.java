package atividade1.exercicio12;

public class Main {
    public static class Produto {
        public String nome;
        public double preco;
        public int quantidade;
    }

    private static Produto criarProduto() {
        return new Produto();
    }

    public static void main(String[] args) {
        Produto produto1 = criarProduto();
        Produto produto2 = criarProduto();

        produto1.nome = "Caderno";
        produto1.preco = 20;
        produto1.quantidade = 10;

        produto2.nome = "Caneta";
        produto2.preco = 3;
        produto2.quantidade = 20;

        produto1.quantidade += 5;
        produto1.quantidade -= 3;

        produto2.quantidade += 10;
        produto2.quantidade -= 5;

        System.out.println(produto1.nome + ": " + produto1.quantidade);
        System.out.println(produto2.nome + ": " + produto2.quantidade);
    }
}
    

