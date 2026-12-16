package atividade4;
public class Produto {
    String nome;
    int preco;
    int quantidade;

    public void ccalcularValorEstoque(){
        System.out.println("O valor total do estoque é: de R$" + preco + quantidade);
    }

    public void exibirProduto(){
        System.out.println("O produto é: " + nome + ", Preço: R$" + preco + ", Quantidade: " + quantidade);
    }

    public static void main(String[] args){
        Produto produto1 = new Produto();
        produto1.nome ="Xampoo da xuxa";
        produto1.preco = 50;
        produto1.quantidade = 20;
        produto1.ccalcularValorEstoque();
        produto1.exibirProduto();

        Produto produto2 = new Produto();
        produto2.nome = "Perfume Alfazema";
        produto2.preco= 100;
        produto2.quantidade =39;
        produto2.ccalcularValorEstoque();
        produto2.exibirProduto();

        Produto produto3 = new Produto();
        produto3.nome = "Sabonete";
        produto3.preco = 10;
        produto3.quantidade = 100;
        produto3.ccalcularValorEstoque();
        produto3.exibirProduto();
    }
}