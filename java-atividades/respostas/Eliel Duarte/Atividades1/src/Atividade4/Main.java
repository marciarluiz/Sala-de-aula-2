package Atividade4;

public class Main {
    public static void main(String[] args){
        Produto produto1 = new Produto("Cuscuz",14.0,2);
        Produto produto2 = new Produto("Arroz",13.0,2);
        Produto produto3 = new Produto("Macarrão",43.0,2);


        produto1.exibirProduto();
        produto2.exibirProduto();
        produto3.exibirProduto();


        System.out.println(produto1.calcularValorEstoque());
        System.out.println(produto2.calcularValorEstoque());
        System.out.println(produto3.calcularValorEstoque());
    }




}
