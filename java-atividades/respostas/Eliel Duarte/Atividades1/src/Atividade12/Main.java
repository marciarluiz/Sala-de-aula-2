package Atividade12;

public class Main {
    public static void main(String[] args){

        Produto produto1 = new Produto("Arroz",23.3, 21);
        Produto produto2 = new Produto("Feijão",13.3, 10);


        produto1.adicionarEstoque(3);
        produto2.adicionarEstoque(9);

        produto2.removerEstoque(2);

        System.out.println(produto1.mostrarEstoque());
        System.out.println(produto2.mostrarEstoque());
    }
}
