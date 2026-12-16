package Atividade4;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco, int quantidade){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    public double calcularValorEstoque(){
      return  preco * quantidade;
    }
    public void exibirProduto(){
        System.out.println("nome "+ nome);
        System.out.println("preço " + preco);
        System.out.println("quantidade "+ quantidade );
    }
}
