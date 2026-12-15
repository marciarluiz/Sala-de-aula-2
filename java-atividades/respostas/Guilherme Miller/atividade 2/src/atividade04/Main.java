package atividade04;

public class Main {
    public static void main(String[] args) {
        ProdutoEletronico eletronico1 = new ProdutoEletronico("Notebook", 3200.00, 24);
        ProdutoEletronico eletronico2 = new ProdutoEletronico("Tablet", 1500.00, 12);
        ProdutoAlimenticio alimento1 = new ProdutoAlimenticio("Arroz 1kg", 8.90, "20/01/2027");
        ProdutoAlimenticio alimento2 = new ProdutoAlimenticio("Leite 1L", 5.50, "10/04/2027");

        eletronico1.exibirInformacoes();
        System.out.println();

        eletronico2.exibirInformacoes();
        System.out.println();

        alimento1.exibirInformacoes();
        System.out.println();

        alimento2.exibirInformacoes();
    }
}